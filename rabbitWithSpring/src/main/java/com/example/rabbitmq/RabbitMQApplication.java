package com.example.rabbitmq;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.web.servlet.support.SpringBootServletInitializer;

@SpringBootApplication
public class RabbitMQApplication extends SpringBootServletInitializer {

  public static void main(String[] args) {
    SpringApplication.run(RabbitMQApplication.class, args);
  }

}
