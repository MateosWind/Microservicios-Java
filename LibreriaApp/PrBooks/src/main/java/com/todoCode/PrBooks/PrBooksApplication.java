package com.todoCode.PrBooks;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

@SpringBootApplication
@EnableFeignClients
public class PrBooksApplication {

	public static void main(String[] args) {
		SpringApplication.run(PrBooksApplication.class, args);
	}

}
