package com.example.cache_default;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cache.annotation.EnableCaching;

@SpringBootApplication
@EnableCaching
public class CacheDefaultApplication {

	public static void main(String[] args) {
		SpringApplication.run(CacheDefaultApplication.class, args);
	}

}
