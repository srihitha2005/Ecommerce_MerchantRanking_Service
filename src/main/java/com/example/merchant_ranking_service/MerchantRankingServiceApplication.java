package com.example.merchant_ranking_service;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableScheduling
public class MerchantRankingServiceApplication {

	public static void main(String[] args) {
		SpringApplication.run(MerchantRankingServiceApplication.class, args);
	}
}
