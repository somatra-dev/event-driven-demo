package co.istad.demo.event_driven.domain.dto.order;

import java.math.BigDecimal;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class CreateOrder  {
    private String customerName;
    private String customerEmail;
    private String shippingAddress;
    private BigDecimal totalAmount;


}
