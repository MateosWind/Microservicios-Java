package com.todoCode.PrAuthor;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

@SpringBootApplication
@EnableFeignClients
public class PrAuthorApplication {

	public static void main(String[] args) {
		SpringApplication.run(PrAuthorApplication.class, args);
	}

}
