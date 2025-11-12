package com.example.accountbulk.dto;

import java.util.Map;

public class AccountUpdateQuery {

	private Map<String, Object> whereQuery;
	private Map<String, Object> updateQuery;

	public AccountUpdateQuery() {
	}

	public AccountUpdateQuery(Map<String, Object> whereQuery, Map<String, Object> updateQuery) {
		this.whereQuery = whereQuery;
		this.updateQuery = updateQuery;
	}

	public Map<String, Object> getWhereQuery() {
		return whereQuery;
	}

	public void setWhereQuery(Map<String, Object> whereQuery) {
		this.whereQuery = whereQuery;
	}

	public Map<String, Object> getUpdateQuery() {
		return updateQuery;
	}

	public void setUpdateQuery(Map<String, Object> updateQuery) {
		this.updateQuery = updateQuery;
	}
}

