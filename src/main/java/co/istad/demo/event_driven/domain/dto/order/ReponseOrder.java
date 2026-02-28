package co.istad.demo.event_driven.domain.dto.order;

import java.math.BigDecimal;

import lombok.Builder;

@Builder
public record ReponseOrder(
    String id,
    String customerName,
    String customerEmail,
    String shippingAddress,
    BigDecimal totalAmount,
    String status
) {

}
