package com.example.accountbulk.service;

import java.util.ArrayList;
import java.util.List;

import org.bson.Document;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.stereotype.Service;

import com.example.accountbulk.model.Account;
import com.mongodb.client.model.BulkWriteOptions;
import com.mongodb.client.model.Filters;
import com.mongodb.client.model.UpdateOneModel;
import com.mongodb.client.model.UpdateOptions;
import com.mongodb.client.model.WriteModel;

@Service
public class AccountBulkService {

    @Autowired
    private MongoTemplate mongoTemplate;

    public void bulkUpsertAccounts(List<Account> accounts) {
        List<WriteModel<Document>> operations = new ArrayList<>();

        for (Account account : accounts) {
            for (var rel : account.getAccountCustomerRelation()) {

                // --- Common filter based on composite key ---
                Document filter = new Document()
                        .append("accountNumber", account.getAccountNumber())
                        .append("productCode", account.getProductCode())
                        .append("accountCustomerRelation.customerKey.custId", rel.getCustomerKey().getCustId());

                // --- Update existing record if relation already exists ---
                Document updateExisting = new Document("$set",
                        new Document("accountCustomerRelation.$[rel].blockLetterIndicator", rel.getBlockLetterIndicator())
                                .append("accountCustomerRelation.$[rel].customerKey.customerBankId", rel.getCustomerKey().getCustomerBankId()));

                UpdateOptions updateOptions = new UpdateOptions()
                        .arrayFilters(List.of(
                                Filters.eq("rel.customerKey.custId", rel.getCustomerKey().getCustId())
                        ))
                        .upsert(false);

                operations.add(new UpdateOneModel<>(filter, updateExisting, updateOptions));

                // --- Insert new relation if not already present ---
                Document upsertFilter = new Document()
                        .append("accountNumber", account.getAccountNumber())
                        .append("productCode", account.getProductCode());

                Document addToSet = new Document("$addToSet",
                        new Document("accountCustomerRelation",
                                new Document("blockLetterIndicator", rel.getBlockLetterIndicator())
                                        .append("customerKey",
                                                new Document("custId", rel.getCustomerKey().getCustId())
                                                        .append("customerBankId", rel.getCustomerKey().getCustomerBankId())
                                        )));

                UpdateOptions upsertOptions = new UpdateOptions().upsert(true);
                operations.add(new UpdateOneModel<>(upsertFilter, addToSet, upsertOptions));
            }
        }

        if (!operations.isEmpty()) {
            mongoTemplate
                    .getCollection("account")
                    .bulkWrite(operations, new BulkWriteOptions().ordered(false));
        }
    }
}
