package com.springproject.smartedu;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@SpringBootApplication
@EnableJpaRepositories("com.springproject.smartedu.repository")
@EntityScan("com.springproject.smartedu.model")
@EnableJpaAuditing(auditorAwareRef = "auditAwareImpl")
public class SmartEduApplication {

	public static void main(String[] args) {
		SpringApplication.run(SmartEduApplication.class, args);
	}

}
