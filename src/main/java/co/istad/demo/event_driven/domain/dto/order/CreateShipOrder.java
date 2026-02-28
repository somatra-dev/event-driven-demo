package co.istad.demo.event_driven.domain.dto.order;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@Data
@NoArgsConstructor
public class CreateShipOrder {
    String trackingNumber;
    String shippingCarrier;
}
