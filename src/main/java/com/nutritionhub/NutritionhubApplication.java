package com.nutritionhub;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

@SpringBootApplication
@EnableJpaAuditing
public class NutritionhubApplication {

	public static void main(String[] args) {
		SpringApplication.run(NutritionhubApplication.class, args);
	}

}
