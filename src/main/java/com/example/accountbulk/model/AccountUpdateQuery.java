package com.example.accountbulk.model;

import java.util.Map;

public class AccountUpdateQuery {

	private Map<String, String> whereQuery;
    private Map<String, String> updateQuery;

    public AccountUpdateQuery() {}

    public AccountUpdateQuery(Map<String, String> whereQuery, Map<String, String> updateQuery) {
        this.whereQuery = whereQuery;
        this.updateQuery = updateQuery;
    }

    public Map<String, String> getWhereQuery() {
        return whereQuery;
    }

    public void setWhereQuery(Map<String, String> whereQuery) {
        this.whereQuery = whereQuery;
    }

    public Map<String, String> getUpdateQuery() {
        return updateQuery;
    }

    public void setUpdateQuery(Map<String, String> updateQuery) {
        this.updateQuery = updateQuery;
    }
}