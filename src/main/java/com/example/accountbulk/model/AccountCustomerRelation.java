package com.example.accountbulk.model;

public class AccountCustomerRelation {
	
	private String blockLetterIndicator;
	private CustomerKey customerKey;

	public String getBlockLetterIndicator() {
		return blockLetterIndicator;
	}

	public void setBlockLetterIndicator(String blockLetterIndicator) {
		this.blockLetterIndicator = blockLetterIndicator;
	}

	public CustomerKey getCustomerKey() {
		return customerKey;
	}

	public void setCustomerKey(CustomerKey customerKey) {
		this.customerKey = customerKey;
	}
}