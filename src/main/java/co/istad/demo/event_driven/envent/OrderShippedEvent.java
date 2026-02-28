package co.istad.demo.event_driven.envent;

import java.time.LocalDateTime;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class OrderShippedEvent {
    private String orderId;
    private String trackingNumber;
    private String shippingCarrier;
    private LocalDateTime shippedAt;
    private LocalDateTime estimatedDelivery;

}
