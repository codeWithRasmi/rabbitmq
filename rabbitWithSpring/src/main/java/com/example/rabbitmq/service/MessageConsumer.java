package com.example.rabbitmq.service;

import com.example.rabbitmq.config.RabbitMQConfig;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Service;

@Service
public class MessageConsumer {

  @RabbitListener(queues = RabbitMQConfig.QUEUE_NAME)
  public void receive(String message) {
    System.out.println("📥 Received message: " + message);
  }
}
