package com.example.accountbulk;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;

@SpringBootApplication
public class Application {

	public static void main(String[] args) {
		SpringApplication.run(Application.class, args);
	}

	 @Bean
	    public OpenAPI accountBulkOpenAPI() {
	        return new OpenAPI()
	                .info(new Info()
	                        .title("Account Bulk Upsert API")
	                        .description("Spring Boot + MongoDB Bulk Upsert Example using MongoTemplate")
	                        .version("1.0.0"));
	    }
}
