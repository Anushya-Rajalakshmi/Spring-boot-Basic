package com.example.overall_project;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cache.annotation.EnableCaching;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableScheduling
@EnableCaching
public class OverallProjectApplication {

	public static void main(String[] args) {
		SpringApplication.run(OverallProjectApplication.class, args);
	}

}
