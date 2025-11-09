# Secrets Management

| Secret | Description | Location |
|--------|-------------|----------|
| `PAYMENT_PSP_API_KEY` | API key for payment provider | Vault path `secret/payment/api-key` |
| `PAYMENT_PSP_WEBHOOK_SECRET` | Signature secret for webhook | Vault path `secret/payment/webhook-secret` |
| `PAYMENT_DATABASE_URL` | JDBC URL for Postgres | Vault path `database/payment/url` |

## Loading Secrets Locally

```bash
export PAYMENT_PSP_API_KEY=$(vault kv get -field=api-key secret/payment)
export PAYMENT_PSP_WEBHOOK_SECRET=$(vault kv get -field=webhook-secret secret/payment)
export PAYMENT_DATABASE_URL=jdbc:postgresql://localhost:5432/payment
```

## Production Checklist

- Rotate secrets monthly
- Grant read-only access to deployment pipelines
- Never log API keys or payloads containing card data
- Use PSP client libraries to minimize PCI scope

