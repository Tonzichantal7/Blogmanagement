package org.example.blogmanagement.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.data.mongodb.repository.config.EnableMongoRepositories;

@Configuration
@EnableJpaRepositories(basePackages = "org.example.blogmanagement.Repository.JpaRepo")
@EnableMongoRepositories(basePackages = "org.example.blogmanagement.Repository.MongoRepo")
public class PersistenceConfig {
}


