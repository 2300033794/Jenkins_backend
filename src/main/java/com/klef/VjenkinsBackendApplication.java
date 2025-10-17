package com.klef;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.web.servlet.support.SpringBootServletInitializer;

@SpringBootApplication
public class VjenkinsBackendApplication extends SpringBootServletInitializer{

	public static void main(String[] args) {
		SpringApplication.run(VjenkinsBackendApplication.class, args);
		System.out.println("running!!");
	}

}
