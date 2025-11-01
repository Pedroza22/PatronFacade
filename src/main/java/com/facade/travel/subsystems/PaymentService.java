package com.facade.travel.subsystems;

import java.math.BigDecimal;
import java.util.UUID;

/**
 * Servicio de pagos (subsystem).
 * Simula el procesamiento de pagos.
 */
public class PaymentService {
    public String processPayment(BigDecimal amount) {
        // Lógica simulada de pago
        String paymentId = "PM-" + UUID.randomUUID();
        return "Payment processed: $" + amount + " (id=" + paymentId + ")";
    }
}