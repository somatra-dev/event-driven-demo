package co.istad.demo.event_driven.controller;

import java.math.BigDecimal;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import co.istad.demo.event_driven.domain.Payment;
import co.istad.demo.event_driven.domain.dto.order.CreateOrder;
import co.istad.demo.event_driven.domain.dto.order.CreateShipOrder;
import co.istad.demo.event_driven.domain.dto.order.ReponseOrder;
import co.istad.demo.event_driven.domain.dto.payment.CreatePayment;
import co.istad.demo.event_driven.service.OrderService;
import co.istad.demo.event_driven.service.PaymentService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@RestController
@RequestMapping("/api/full-processes")
@RequiredArgsConstructor
@Slf4j
public class DemoController {

    private final OrderService orderService;
    private final PaymentService paymentService;

    @GetMapping()
    public ResponseEntity<String> runFullDemo() {
        log.info("🚀 Starting full event-driven demo process...");
        
        try {
            // Step 1: Create CreateOrderRequest
            CreateOrder orderRequest = new CreateOrder();
            orderRequest.setCustomerName("John Doe");
            orderRequest.setCustomerEmail("john@example.com");
            orderRequest.setTotalAmount(new BigDecimal("149.99"));
            orderRequest.setShippingAddress("123 Main St, New York, NY");
            
            // Create order using service
            log.info("1️⃣ Creating order...");
            ReponseOrder orderResponse = orderService.createOrder(orderRequest);
            
            // Step 2: Create ProcessPaymentRequest
            CreatePayment paymentRequest = new CreatePayment();
            paymentRequest.setOrderId(orderResponse.id());
            paymentRequest.setAmount(orderResponse.totalAmount());
            paymentRequest.setPaymentMethod("CREDIT_CARD");
            
            // Process payment
            log.info("2️⃣ Processing payment...");
            Payment paymentResponse = paymentService.processPayment(paymentRequest);
            
            // Step 3: Ship order if payment successful
            if (paymentResponse.getStatus().name().equals("COMPLETED")) {
                log.info("3️⃣ Shipping order...");
                
                CreateShipOrder shipRequest = new CreateShipOrder();
                shipRequest.setTrackingNumber("TRK" + System.currentTimeMillis());
                shipRequest.setShippingCarrier("FedEx");
                
                orderService.shipOrder(orderResponse.id(), shipRequest);
            }
            
            log.info("✅ Demo completed successfully!");
            return ResponseEntity.ok("Demo completed! Check logs for event flow.");
            
        } catch (Exception e) {
            log.error("❌ Demo failed: {}", e.getMessage(), e);
            return ResponseEntity.internalServerError()
                .body("Demo failed: " + e.getMessage());
        }
    }
}
