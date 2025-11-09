package io.enouveau.payment.webhook;

import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/webhooks/payments")
@Slf4j
public class WebhookController {

    @PostMapping
    public ResponseEntity<Void> handleWebhook(@RequestHeader("X-Signature") String signature,
                                              @RequestBody String payload) {
        log.info("Received webhook signature={} payload={}...", signature, payload.substring(0, Math.min(80, payload.length())));
        return ResponseEntity.ok().build();
    }
}
