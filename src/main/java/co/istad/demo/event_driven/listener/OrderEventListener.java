package co.istad.demo.event_driven.listener;

import org.springframework.context.event.EventListener;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Component;
import org.springframework.transaction.event.TransactionPhase;
import org.springframework.transaction.event.TransactionalEventListener;

import co.istad.demo.event_driven.envent.OrderCreateEvent;
import co.istad.demo.event_driven.envent.OrderShippedEvent;
import lombok.extern.slf4j.Slf4j;

@Component
@Slf4j
public class OrderEventListener {

    // Synchronous event handling (default)
    @EventListener
    public void handleOrderCreatedSync(OrderCreateEvent event) {
        log.info("[SYNC] Order created event received for order: {}", event.getOrderId());
        log.info("Customer: {}, Email: {}, Amount: ${}", 
            event.getCustomerName(), 
            event.getCustomerEmail(), 
            event.getTotalAmount());
        
        // Perform immediate actions
        validateOrder(event);
        checkInventory(event);
    }
    
    // Asynchronous event handling
    @Async
    @EventListener
    public void handleOrderCreatedAsync(OrderCreateEvent event) {
        log.info("[ASYNC] Processing order created event for: {}", event.getOrderId());
        
        // Simulate time-consuming task
        try {
            Thread.sleep(2000);
            log.info("[ASYNC] Completed processing for order: {}", event.getOrderId());
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
    
    // Transactional event handling (after commit)
    @TransactionalEventListener(phase = TransactionPhase.AFTER_COMMIT)
    public void handleOrderCreatedAfterCommit(OrderCreateEvent event) {
        log.info("[AFTER COMMIT] Order transaction committed for: {}", event.getOrderId());
        // Safe to perform actions that depend on successful transaction
        updateWarehouseSystem(event);
    }
    
    @EventListener
    public void handleOrderShipped(OrderShippedEvent event) {
        log.info("Order shipped event received for order: {}", event.getOrderId());
        log.info("Tracking: {}, Carrier: {}, Estimated Delivery: {}", 
            event.getTrackingNumber(),
            event.getShippingCarrier(),
            event.getEstimatedDelivery());
        
        // Update logistics system
        updateLogistics(event);
    }
    
    private void validateOrder(OrderCreateEvent event) {
        log.info("Validating order: {}", event.getOrderId());
        // Add validation logic
    }
    
    private void checkInventory(OrderCreateEvent event) {
        log.info("Checking inventory for order: {}", event.getOrderId());
        // Add inventory check logic
    }
    
    private void updateWarehouseSystem(OrderCreateEvent event) {
        log.info("Updating warehouse system for order: {}", event.getOrderId());
        // Add warehouse update logic
    }
    
    private void updateLogistics(OrderShippedEvent event) {
        log.info("Updating logistics system with tracking: {}", event.getTrackingNumber());
        // Add logistics update logic
    }
}
