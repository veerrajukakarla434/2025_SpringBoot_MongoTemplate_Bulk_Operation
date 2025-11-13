package com.example.accountbulk.model;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import org.springframework.data.mongodb.core.query.Criteria;
import org.springframework.data.mongodb.core.query.Query;
import org.springframework.data.mongodb.core.query.Update;
import org.springframework.stereotype.Component;

@Component
public class AccountQueryBuilder {

	public static List<AccountQueryDao> buildQueryList(List<Account> accounts) {
        List<AccountQueryDao> queryList = new ArrayList<>();

        for (Account account : accounts) {
            for (AccountCustomerRelation rel : account.getAccountCustomerRelation()) {

                String custId = rel.getCustomerKey().getCustId();

                // === 1️⃣ Update existing element ===
                Query updateQuery = new Query();
                updateQuery.addCriteria(Criteria.where("accountNumber").is(account.getAccountNumber()));
                updateQuery.addCriteria(Criteria.where("productCode").is(account.getProductCode()));
                updateQuery.addCriteria(Criteria.where("accountCustomerRelation.customerKey.custId").is(custId));

                Update updateExisting = new Update()
                        .set("accountCustomerRelation.$.blockLetterIndicator", rel.getBlockLetterIndicator())
                        .set("accountCustomerRelation.$.customerKey.customerBankId", rel.getCustomerKey().getCustomerBankId());

                queryList.add(new AccountQueryDao(updateQuery, updateExisting));

                // === 2️⃣ Fallback upsert (if array/element missing) ===
                Query pushQuery = new Query();
                pushQuery.addCriteria(Criteria.where("accountNumber").is(account.getAccountNumber()));
                pushQuery.addCriteria(Criteria.where("productCode").is(account.getProductCode()));

                Update pushUpdate = new Update()
                        .addToSet("accountCustomerRelation", rel) // safely adds only if not present
                        .setOnInsert("accountNumber", account.getAccountNumber())
                        .setOnInsert("productCode", account.getProductCode());

                queryList.add(new AccountQueryDao(pushQuery, pushUpdate));
            }
        }

        return queryList;
    }
}