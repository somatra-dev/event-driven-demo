package co.istad.demo.event_driven.listener;

import org.springframework.context.event.EventListener;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Component;

import co.istad.demo.event_driven.envent.OrderCreateEvent;
import co.istad.demo.event_driven.envent.OrderShippedEvent;
import co.istad.demo.event_driven.envent.PaymentProcessedEvent;
import lombok.extern.slf4j.Slf4j;

@Component
@Slf4j
public class NotificationEventListener {

    @EventListener
    public void sendOrderConfirmation(OrderCreateEvent event) {
        log.info("📧 Sending order confirmation email to: {}", event.getCustomerEmail());
        log.info("Email Content: Dear {}, your order #{} has been created. Amount: ${}", 
            event.getCustomerName(),
            event.getOrderId(),
            event.getTotalAmount());
        
        // Simulate email sending
        try {
            Thread.sleep(500);
            log.info("✅ Order confirmation email sent successfully");
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
    
    @Async
    @EventListener
    public void sendShippingNotification(OrderShippedEvent event) {
        log.info("📦 Sending shipping notification for order: {}", event.getOrderId());
        log.info("Tracking number: {}, Carrier: {}", 
            event.getTrackingNumber(), 
            event.getShippingCarrier());
        
        // Simulate notification sending
        try {
            Thread.sleep(1000);
            log.info("✅ Shipping notification sent");
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
    
    @EventListener
    public void sendPaymentReceipt(PaymentProcessedEvent event) {
        if ("COMPLETED".equals(event.getStatus())) {
            log.info("💰 Sending payment receipt for transaction: {}", event.getTransactionId());
            log.info("Order: {}, Amount: ${}, Method: {}", 
                event.getOrderId(),
                event.getAmount(),
                event.getPaymentMethod());
            
            // Simulate receipt generation and sending
            try {
                Thread.sleep(300);
                log.info("✅ Payment receipt sent");
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        } else if ("FAILED".equals(event.getStatus())) {
            log.warn("❌ Payment failed for order: {}. Sending failure notification.", event.getOrderId());
        }
    }
}
