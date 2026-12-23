package com.example.test;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import io.github.cdimascio.dotenv.Dotenv;

@SpringBootApplication
public class TestApplication {

	public static void main(String[] args) {

		// config dotenv
		Dotenv dotenv = Dotenv.configure().ignoreIfMissing().load();

		// Type inference
		dotenv.entries().forEach(entry -> System.setProperty(entry.getKey(), entry.getValue()));


		SpringApplication.run(TestApplication.class, args);
	}

}
