package com.example.accountbulk.model;

import java.util.List;

public class Account {
	private String accountNumber;
	private String productCode;
	private List<AccountCustomerRelation> accountCustomerRelation;

	public String getAccountNumber() {
		return accountNumber;
	}

	public void setAccountNumber(String accountNumber) {
		this.accountNumber = accountNumber;
	}

	public String getProductCode() {
		return productCode;
	}

	public void setProductCode(String productCode) {
		this.productCode = productCode;
	}

	public List<AccountCustomerRelation> getAccountCustomerRelation() {
		return accountCustomerRelation;
	}

	public void setAccountCustomerRelation(List<AccountCustomerRelation> accountCustomerRelation) {
		this.accountCustomerRelation = accountCustomerRelation;
	}
}

