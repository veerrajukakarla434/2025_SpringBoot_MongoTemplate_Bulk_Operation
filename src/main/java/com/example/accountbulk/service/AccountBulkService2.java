package com.example.accountbulk.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.mongodb.core.BulkOperations;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.stereotype.Service;

import com.example.accountbulk.model.Account;
import com.example.accountbulk.model.AccountQueryBuilder;
import com.example.accountbulk.model.AccountQueryDao;
import com.mongodb.bulk.BulkWriteResult;

@Service
public class AccountBulkService2 {
	
	@Autowired
    private MongoTemplate mongoTemplate;

    @Autowired
    private AccountQueryBuilder accountQueryBuilder;

    public void processBulk(List<Account> accounts) {

        // 1️⃣ Build query lists
        List<AccountQueryDao> updateQueries = accountQueryBuilder.buildUpdateQueries(accounts);
        List<AccountQueryDao> upsertQueries = accountQueryBuilder.buildUpsertQueries(accounts);

        // 2️⃣ Run bulk update
        BulkOperations updateOps = mongoTemplate.bulkOps(BulkOperations.BulkMode.UNORDERED, Account.class);
        updateQueries.forEach(qd -> updateOps.updateOne(qd.getQuery(), qd.getUpdate()));
        BulkWriteResult updateResult = updateOps.execute();

        int updatedCount = updateResult.getModifiedCount();

        System.out.println("🔹 Updated records count: " + updatedCount);
        System.out.println("🔹 Total records expected: " + updateQueries.size());

        // 3️⃣ If not all updated, perform upserts
        if (updatedCount < updateQueries.size()) {
            System.out.println("⚙️ Performing upserts for missing records...");
            BulkOperations upsertOps = mongoTemplate.bulkOps(BulkOperations.BulkMode.UNORDERED, Account.class);
            upsertQueries.forEach(qd -> upsertOps.upsert(qd.getQuery(), qd.getUpdate()));
            BulkWriteResult upsertResult = upsertOps.execute();

            System.out.println("✅ Upserted new records: " + upsertResult.getUpserts().size());
        } else {
            System.out.println("✅ All records updated successfully — no upserts needed.");
        }
    }
}