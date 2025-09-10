package com.example.MongoDbRestApiApplicationAuthentication;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cache.annotation.EnableCaching;
import org.springframework.data.mongodb.repository.config.EnableMongoRepositories;

@SpringBootApplication
@EnableMongoRepositories(basePackages = "com.example.MongoDbRestApiApplicationAuthentication.Repository")
@EnableCaching
public class MongoDbRestApiApplicationAuthenticationApplication {

	public static void main(String[] args) {
		SpringApplication.run(MongoDbRestApiApplicationAuthenticationApplication.class, args);
	}

}
