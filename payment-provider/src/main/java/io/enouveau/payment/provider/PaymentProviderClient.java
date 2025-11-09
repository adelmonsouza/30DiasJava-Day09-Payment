package io.enouveau.payment.provider;

import io.enouveau.payment.core.dto.PaymentRequest;
import org.springframework.stereotype.Component;

@Component
public class PaymentProviderClient {

    public ProviderResponse createPaymentIntent(PaymentRequest request) {
        // simulate PSP response
        return new ProviderResponse("psp-" + request.orderId());
    }

    public record ProviderResponse(String id) { }
}
