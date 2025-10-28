package edu.itba.class11.exchange.boot;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@SpringBootApplication
@ComponentScan(basePackages = "edu.itba.class11.exchange")
@EnableJpaRepositories(basePackages = "edu.itba.class11.exchange")
@EntityScan(basePackages = "edu.itba.class11.exchange")
public class Application {

	public static void main(String[] args) {
		SpringApplication.run(Application.class, args);
	}
}
