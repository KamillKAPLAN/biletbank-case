package com.kkaplan.bilet_bank;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;

@ComponentScan(basePackages = {"com.kkaplan"})
@SpringBootApplication
public class BiletBankApplication {

	public static void main(String[] args) {
		SpringApplication.run(BiletBankApplication.class, args);
	}

}
