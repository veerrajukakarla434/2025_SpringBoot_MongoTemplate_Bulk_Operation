package com.example.accountbulk.model;

import java.util.ArrayList;
import java.util.List;

import org.springframework.data.mongodb.core.query.Criteria;
import org.springframework.data.mongodb.core.query.Query;
import org.springframework.data.mongodb.core.query.Update;
import org.springframework.stereotype.Component;

@Component
public class AccountQueryBuilder {

	// Build only the "update existing" queries
    public List<AccountQueryDao> buildUpdateQueries(List<Account> accounts) {
        List<AccountQueryDao> queryList = new ArrayList<>();

        for (Account account : accounts) {
            for (AccountCustomerRelation rel : account.getAccountCustomerRelation()) {

                String custId = rel.getCustomerKey().getCustId();

                Query query = new Query();
                query.addCriteria(Criteria.where("accountNumber").is(account.getAccountNumber()));
                query.addCriteria(Criteria.where("productCode").is(account.getProductCode()));
                query.addCriteria(Criteria.where("accountCustomerRelation.customerKey.custId").is(custId));

                Update update = new Update()
                        .set("accountCustomerRelation.$.blockLetterIndicator", rel.getBlockLetterIndicator())
                        .set("accountCustomerRelation.$.customerKey.customerBankId",
                                rel.getCustomerKey().getCustomerBankId());

                queryList.add(new AccountQueryDao(query, update));
            }
        }
        return queryList;
    }

    // Build only the "upsert (insert or add new)" queries
    public List<AccountQueryDao> buildUpsertQueries(List<Account> accounts) {
        List<AccountQueryDao> queryList = new ArrayList<>();

        for (Account account : accounts) {
            for (AccountCustomerRelation rel : account.getAccountCustomerRelation()) {

                Query query = new Query();
                query.addCriteria(Criteria.where("accountNumber").is(account.getAccountNumber()));
                query.addCriteria(Criteria.where("productCode").is(account.getProductCode()));

                Update update = new Update()
                        .addToSet("accountCustomerRelation", rel)
                        .setOnInsert("accountNumber", account.getAccountNumber())
                        .setOnInsert("productCode", account.getProductCode());

                queryList.add(new AccountQueryDao(query, update));
            }
        }
        return queryList;
    }
}