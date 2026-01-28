# Event-Driven Automation Engine

A **modular, event-driven automation platform** built with Java and Spring Boot, designed to process events, evaluate business rules, and execute real-world actions asynchronously.

This project is a **portfolio-grade backend system**, focusing on architecture, messaging, scalability, and clean design — not just CRUD operations.

---
![Java](https://img.shields.io/badge/Java-17-blue?logo=java)
![Spring Boot](https://img.shields.io/badge/SpringBoot-3.2-green?logo=springboot)
![Kafka](https://img.shields.io/badge/Kafka-%23E10000?logo=apachekafka)
![RabbitMQ](https://img.shields.io/badge/RabbitMQ-FF6600?logo=rabbitmq)
![Redis](https://img.shields.io/badge/Redis-DC382D?logo=redis)
![Docker](https://img.shields.io/badge/Docker-2496ED?logo=docker)
---

## 🚀 What is this project?

The Event-Driven Automation Engine receives **domain events**, evaluates **business rules**, and triggers **actions** such as:

- Sending emails
- Calling external webhooks
- Logging or extending with new integrations

All actions are executed **asynchronously** using message brokers, ensuring **decoupling, scalability, and fault tolerance**.

> <h3>⚠️ Projeto experimental</h3>
> 
> Este repositório existe como um laboratório de aprendizado para explorar arquiteturas orientadas a eventos, mensageria e processamento assíncrono.
> 
> <strong>Não tem como objetivo ser um produto pronto para produção.</strong>

---

## 🧠 Key Concepts

- **Event-driven architecture**
- **Monolithic Modular Design** (ready to evolve into microservices)
- **Asynchronous processing**
- **Rule-based automation**
- **Idempotency and deduplication**
- **Clean code and extensibility**

---

## 🏗️ Architecture Overview
High-level flow:

HTTP API
→ Kafka (Event Stream)
→ Rule Engine
→ Redis (Deduplication)
→ RabbitMQ (Action Queue)
→ Action Executor
→ Email / Webhook / Log

Each layer has a **single responsibility** and communicates through well-defined contracts.

#### Event Flow
![Event Flow](docs/event-flow.png)
```text
Legend:
- Each block = component
- Arrows = event flow
- Async = Kafka / RabbitMQ
```
#### Architecture Diagram
![architecture-diagram.png](docs/architecture-diagram.png)
```text
Legend:
- Clear separation of responsibilities
- Facilitates future extensions or microservices
```

#### Sequence Flow
![sequence-flow.png](docs/sequence-flow.png)
```text
Legend:
- Shows who calls whom
- Highlights async communication via Kafka/RabbitMQ
- Excellent for understanding event propagation
```
---

## 🧩 Modules

### 📥 Event API
- REST endpoint to receive events
- Immutable event model
- JSON serialization with Jackson

### 🔄 Kafka
- Event streaming backbone
- Decouples producers from consumers

### 📏 Rule Engine
- Rules evaluated based on event type and payload
- Rules implemented as independent components
- No hard-coded conditionals

### 🧠 Redis
- Prevents duplicate processing
- Deterministic event keys (`eventType + payload hash`)
- TTL-based idempotency

### 📬 RabbitMQ
- Asynchronous execution of actions
- Rules enqueue intentions, not executions

## ⚙️ Actions (Strategy Pattern)
- SEND_EMAIL → Sends real emails via SMTP
- WEBHOOK → HTTP POST to external systems
- LOG → Simple logging action

> Adding new actions does not require modifying existing code.

### 📧 Email Sending

- Implemented with `JavaMailSender`
- HTML emails supported
- SMTP provider configurable via environment variables
- Tested using Mailtrap (safe for development)

### 🌐 Webhooks

- HTTP POST using Spring WebClient
- Configurable payload
- Timeout handling
- Easily testable with services like `webhook.site`

---

## 🛠️ Tech Stack

- **Java 21**
- **Spring Boot**
- **Kafka**
- **RabbitMQ**
- **Redis**
- **Docker & Docker Compose**
- **Jackson**
- **JavaMailSender**
- **WebClient**

---

## 🔐 Configuration & Secrets

This project follows best practices for handling sensitive data.

❌ No secrets are committed to the repository  
✅ All credentials are loaded from environment variables

Example `.env.example`:

```env
SPRING_PORT=
POSTGRES_URL=
POSTGRES_USERNAME=
POSTGRES_PASSWORD=
KAFKA_SERVER=
KAFKA_GROUP_ID=
RABBITMQ_HOST=
RABBITMQ_PORT=
RABBITMQ_USERNAME=
RABBITMQ_PASSWORD=
REDIS_HOST=
REDIS_PORT=
MAIL_HOST=
MAIL_PORT=
MAIL_USERNAME=
MAIL_PASSWORD=
```
---

## ▶️ Running Locally
Prerequisites

- Docker & Docker Compose
- Java 21+

### Start infrastructure
` docker compose up -d `

### Run application
` ./mvnw spring-boot:run `

### 📬 Example Event
```
{
  "type": "USER_REGISTERED",
  "payload": {
    "email": "user@example.com"
  }
}
```
This event will:
 - Be published to Kafka
 - Match a business rule
 - Enqueue an action
 - Send a welcome email and/or webhook
---

## 🎯 Why this project?

This project was built to demonstrate:
- Real-world backend architecture
- Event-driven systems
- Messaging and async processing
- Clean extensible design
- Production-like concerns (deduplication, retries, decoupling)

It is not a tutorial clone — it is a system designed to grow.

---
## 🔮 Possible Extensions

- JWT authentication
- Rule persistence with PostgreSQL + Flyway
- Retry / DLQ for failed actions
- Metrics and observability
- UI dashboard for rules and events
---

## 👤 Author
Built by ***Eduardo B. Rauta***

Feel free to explore, fork, or reach out.