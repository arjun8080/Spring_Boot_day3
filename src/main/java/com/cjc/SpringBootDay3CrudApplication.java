package com.cjc;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.persistence.autoconfigure.EntityScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
@EnableJpaRepositories(basePackages = "com.cjc.repository")
@EntityScan(basePackages = "com.cjc.model")

@SpringBootApplication
public class SpringBootDay3CrudApplication {

    public static void main(String[] args) {
        SpringApplication.run(SpringBootDay3CrudApplication.class, args);
    }
}