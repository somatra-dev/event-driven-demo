package co.istad.demo.event_driven.envent;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class OrderCreateEvent {

    private String orderId;
    private String customerName;
    private String customerEmail;
    private BigDecimal totalAmount;
    private String shippingAddress;
    private LocalDateTime createdAt;

}
