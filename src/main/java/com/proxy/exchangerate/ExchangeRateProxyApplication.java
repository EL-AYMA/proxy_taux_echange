package com.proxy.exchangerate;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableScheduling
public class ExchangeRateProxyApplication {

	public static void main(String[] args) {
		SpringApplication.run(ExchangeRateProxyApplication.class, args);
	}
}