# Spring Boot RabbitMQ Demo (Gradle)

This project demonstrates how to use **RabbitMQ with Spring Boot** using:
- REST API
- Swagger UI
- Gradle build system

---

## 📌 Architecture Overview

Swagger UI  
→ REST API  
→ RabbitMQ Exchange  
→ Queue  
→ Consumer Listener

---

## 🛠 Prerequisites

- Java 21+
- Gradle (or Gradle Wrapper)
- RabbitMQ running locally

RabbitMQ default ports:
- AMQP: 5672
- Management UI: 15672

Login:
- Username: guest
- Password: guest

---

## ▶️ How to Run

### 1. Start RabbitMQ
Make sure RabbitMQ is running locally.

Check:
http://localhost:15672

---

### 2. Run the Application

```bash
./gradlew bootRun
