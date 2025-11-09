# Day 09 — Payment Service (Spring Boot)

This repository contains the reference implementation for **Day 09** of the #30DiasJava challenge. The goal is to integrate a Spring Boot microservice with an external payment provider safely, covering idempotent requests, webhook processing, circuit breakers, and reporting.

## Key Features

- Spring Boot 3.3 application with modular architecture (`payment-core`, `payment-api`, `payment-webhook`)
- Secure REST client using `WebClient` with TLS, timeouts, and Resilience4j circuit breaker
- Idempotent payment intent creation (PostgreSQL unique constraints + outbox pattern)
- Webhook signature verification and asynchronous processing
- Event publishing via Kafka/RabbitMQ and audit logging
- Test containers support for integration tests (PSP simulation + PostgreSQL)

## Repository Layout

```
Day09Payment/
├── README.md
├── pom.xml
├── payment-api/
│   ├── pom.xml
│   └── src/main/java/io/enouveau/payment/api/PaymentController.java
├── payment-core/
│   ├── pom.xml
│   └── src/main/java/io/enouveau/payment/core/PaymentServiceApplication.java
├── payment-provider/
│   ├── pom.xml
│   └── src/main/java/io/enouveau/payment/provider/PaymentProviderClient.java
├── payment-webhook/
│   ├── pom.xml
│   └── src/main/java/io/enouveau/payment/webhook/WebhookController.java
└── docs/
    ├── ARCHITECTURE.md
    └── SECRETS.md
```

Each module contains minimal starter code so you can run the application end-to-end or expand with the deep dive published on the blog: https://enouveau.io/blog/2025/11/09/payment-service-under-the-hood.html

## Getting Started

```bash
./mvnw clean verify
./mvnw spring-boot:run -pl payment-core
```

By default the app uses in-memory H2 and mocks the external PSP. Provide real credentials via environment variables or Vault when you integrate with Stripe/Adyen/MercadoPago.

## Security Checklist

- API keys injected via environment variables (`PAYMENT_PSP_API_KEY`)
- Webhook signature header validated against `PAYMENT_PSP_WEBHOOK_SECRET`
- `application-secure.yml` kept out of version control (see `.gitignore`)
- Outbox table encrypted at rest; audit logs stored in append-only storage

## Documentation

- `docs/ARCHITECTURE.md` — domain model, sequence diagrams, retry flows
- `docs/SECRETS.md` — instructions to load secrets via HashiCorp Vault or AWS Secrets Manager

## License

MIT

