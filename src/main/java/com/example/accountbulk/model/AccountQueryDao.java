package com.example.accountbulk.model;

import org.springframework.data.mongodb.core.query.Query;
import org.springframework.data.mongodb.core.query.Update;

public class AccountQueryDao {

	 private Query query;
	    private Update update;

	    public AccountQueryDao() {}

	    public AccountQueryDao(Query query, Update update) {
	        this.query = query;
	        this.update = update;
	    }

	    public Query getQuery() {
	        return query;
	    }

	    public void setQuery(Query query) {
	        this.query = query;
	    }

	    public Update getUpdate() {
	        return update;
	    }

	    public void setUpdate(Update update) {
	        this.update = update;
	    }
	}
