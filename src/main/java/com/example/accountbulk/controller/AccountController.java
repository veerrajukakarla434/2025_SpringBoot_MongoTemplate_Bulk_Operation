package com.example.accountbulk.controller;

import com.example.accountbulk.model.Account;
import com.example.accountbulk.service.AccountBulkService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/accounts")
@Tag(name = "Account Bulk APIs", description = "Bulk upsert operations for Accounts")
public class AccountController {

    @Autowired
    private AccountBulkService accountBulkService;

    @Operation(summary = "Bulk upsert accounts", description = "Insert or update account records in bulk using MongoTemplate")
    @PostMapping("/bulk-upsert")
    public String bulkUpsert(@RequestBody List<Account> accounts) {
        accountBulkService.bulkUpsertAccounts(accounts);
        return "✅ Bulk upsert with (accountNumber, productCode, custId) completed successfully!";
    }
}