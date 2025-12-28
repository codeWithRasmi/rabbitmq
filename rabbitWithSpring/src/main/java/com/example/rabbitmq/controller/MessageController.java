package com.example.rabbitmq.controller;

import com.example.rabbitmq.service.MessageProducer;
import io.swagger.v3.oas.annotations.Operation;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/messages")
public class MessageController {

  private final MessageProducer producer;

  public MessageController(MessageProducer producer) {
    this.producer = producer;
  }

  @Operation(summary = "Send message to RabbitMQ")
  @PostMapping("/send")
  public String sendMessage(@RequestParam String message) {
    producer.send(message);
    return "Message sent: " + message;
  }
}
