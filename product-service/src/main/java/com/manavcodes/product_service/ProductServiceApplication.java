package com.manavcodes.product_service;

import com.manavcodes.product_service.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class ProductServiceApplication {

	public static void main(String[] args) {


		SpringApplication.run(ProductServiceApplication.class, args);
	}
		@Bean
		CommandLineRunner run(UserService userService) {
			return args -> {
				userService.CreateUser();
			};
		}

	}




