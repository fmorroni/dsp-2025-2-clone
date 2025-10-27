package edu.itba.class11.exchange.boot;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;

@SpringBootApplication
@ComponentScan(basePackages = "edu.itba.class8.exchange")
public class Application {

  public static void main(String[] args) {
    SpringApplication.run(Application.class, args);
  }
}
