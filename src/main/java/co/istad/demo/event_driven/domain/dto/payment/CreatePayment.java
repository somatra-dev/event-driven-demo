package co.istad.demo.event_driven.domain.dto.payment;

import java.math.BigDecimal;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@Data
@NoArgsConstructor
public class CreatePayment {
    String orderId;
    String paymentMethod;
    BigDecimal amount;

}
