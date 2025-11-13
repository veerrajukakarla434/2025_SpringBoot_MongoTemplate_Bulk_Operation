package com.example.accountbulk.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.accountbulk.model.Account;
import com.example.accountbulk.service.AccountBulkService2;

import io.swagger.v3.oas.annotations.tags.Tag;


@Tag(name = "Account Bulk APIs", description = "Bulk upsert operations for Accounts")
@RestController
@RequestMapping("/accounts")
public class AccountController {

    @Autowired
    private AccountBulkService2 accountBulkService2;

    @PostMapping("/bulk")
    public String bulkUpsert(@RequestBody List<Account> accounts) {
    	accountBulkService2.processBulk(accounts);
        return "Bulk update/upsert executed successfully";
    }
}