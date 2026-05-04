package com.hireconnect.websitecontroller;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

@SpringBootApplication
@EnableFeignClients
@EnableDiscoveryClient
public class WebsiteControllerApplication {

	public static void main(String[] args) {
		SpringApplication.run(WebsiteControllerApplication.class, args);
	}
}