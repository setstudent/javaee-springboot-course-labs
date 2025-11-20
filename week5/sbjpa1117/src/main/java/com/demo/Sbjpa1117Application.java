package com.demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

@SpringBootApplication
@EnableJpaAuditing
public class Sbjpa1117Application {

	public static void main(String[] args) {
		SpringApplication.run(Sbjpa1117Application.class, args);
	}

}
