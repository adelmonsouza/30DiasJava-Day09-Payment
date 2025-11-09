package io.enouveau.payment.core;

import io.enouveau.payment.core.dto.PaymentRequest;
import io.enouveau.payment.core.dto.PaymentResponse;
import io.enouveau.payment.provider.PaymentProviderClient;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class PaymentService {

    private final PaymentProviderClient providerClient;

    public PaymentResponse initiatePayment(PaymentRequest request) {
        var providerResponse = providerClient.createPaymentIntent(request);
        return new PaymentResponse(
                UUID.randomUUID(),
                request.orderId(),
                "INITIATED",
                request.amount(),
                Instant.now()
        );
    }
}
