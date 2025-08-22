package com.projects.airline_eureka_svc;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@EnableEurekaServer
@SpringBootApplication
public class AirlineEurekaSvcApplication {

	public static void main(String[] args) {
		SpringApplication.run(AirlineEurekaSvcApplication.class, args);
	}

}
