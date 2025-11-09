# Architecture — Day 09 Payment Service

## Core Concepts

1. **Payment Core** — domain entities, repositories, outbox pattern
2. **Payment API** — REST endpoints for checkout service
3. **Payment Provider** — external PSP integration using WebClient + Resilience4j
4. **Webhook** — validates signatures and applies status updates

```
Checkout API ──▶ Payment API ──▶ Payment Provider (Stripe/Adyen)
                               │
PSP Webhook ◀──────────────────┘
                               │
                               ▼
                         Outbox Events ──▶ Kafka/RabbitMQ
```

## Data Flow

1. Checkout calls `/api/payments`
2. Service stores payment intent + calls PSP (idempotent)
3. PSP sends webhook → verified signature → status update
4. Outbox table publishes `payment.settled` events for ledger/notifications
5. Scheduled job retries failed outbox rows every minute

## Tables (PostgreSQL)

- `payments`
- `payment_outbox`
- `payment_audit`

## Retry + Resilience

- Resilience4j circuit breaker (`payment-provider`)
- Dead-letter queue for webhook failures
- Idempotency enforced by unique constraint `(order_id, provider_reference)`

