package com.example.accountbulk.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.mongodb.core.BulkOperations;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.stereotype.Service;

import com.example.accountbulk.model.Account;
import com.example.accountbulk.model.AccountQueryBuilder;
import com.example.accountbulk.model.AccountQueryDao;

@Service
public class AccountBulkService2 {

	 @Autowired
	    private MongoTemplate mongoTemplate;

	    public void processBulk(List<Account> accounts) {
	        List<AccountQueryDao> queryList = AccountQueryBuilder.buildQueryList(accounts);

	        // 🔹 Separate $set (update existing) and $push/$addToSet (upsert)
	        BulkOperations bulkOps = mongoTemplate.bulkOps(BulkOperations.BulkMode.UNORDERED, Account.class);

	        for (int i = 0; i < queryList.size(); i += 2) {
	            // index 0: update, index 1: push fallback
	            AccountQueryDao updateDao = queryList.get(i);
	            AccountQueryDao upsertDao = queryList.get(i + 1);

	            bulkOps.updateOne(updateDao.getQuery(), updateDao.getUpdate());
	            bulkOps.upsert(upsertDao.getQuery(), upsertDao.getUpdate());
	        }

	        bulkOps.execute();
	    }
	}