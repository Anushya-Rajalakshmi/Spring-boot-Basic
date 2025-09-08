package com.example.mailTriggering;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableScheduling
public class MailTriggeringApplication {

	public static void main(String[] args) {
		SpringApplication.run(MailTriggeringApplication.class, args);
	}

}
