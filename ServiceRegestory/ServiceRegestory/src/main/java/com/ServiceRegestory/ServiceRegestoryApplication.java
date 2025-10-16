package com.ServiceRegestory;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.netflix.eureka.server.EnableEurekaServer;

@SpringBootApplication
@EnableEurekaServer
public class ServiceRegestoryApplication {

	public static void main(String[] args) {
		SpringApplication.run(ServiceRegestoryApplication.class, args);
	}

}
