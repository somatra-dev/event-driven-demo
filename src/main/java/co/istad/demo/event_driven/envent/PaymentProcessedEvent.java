package co.istad.demo.event_driven.envent;

import java.math.BigDecimal;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class PaymentProcessedEvent {

    private String paymentId;
    private String orderId;
    private BigDecimal amount;
    private String status;
    private String paymentMethod;
    private String transactionId;
}
