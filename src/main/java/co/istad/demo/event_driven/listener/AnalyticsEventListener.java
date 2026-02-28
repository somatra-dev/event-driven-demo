package co.istad.demo.event_driven.listener;

import java.util.concurrent.ConcurrentHashMap;

import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

import co.istad.demo.event_driven.envent.OrderCreateEvent;
import co.istad.demo.event_driven.envent.OrderShippedEvent;
import co.istad.demo.event_driven.envent.PaymentProcessedEvent;
import lombok.extern.slf4j.Slf4j;

@Component
@Slf4j
public class AnalyticsEventListener {

     private final ConcurrentHashMap<String, AnalyticsData> analyticsData = new ConcurrentHashMap<>();
    
    @EventListener
    public void trackOrderCreated(OrderCreateEvent event) {
        log.info("📊 Analytics: Order created - ID: {}, Customer: {}, Amount: ${}", 
            event.getOrderId(), 
            event.getCustomerName(), 
            event.getTotalAmount());
        
        AnalyticsData data = analyticsData.getOrDefault("orders", new AnalyticsData());
        data.incrementCount();
        data.addAmount(event.getTotalAmount());
        analyticsData.put("orders", data);
        
        logCurrentAnalytics();
    }
    
    @EventListener
    public void trackOrderShipped(OrderShippedEvent event) {
        log.info("📊 Analytics: Order shipped - ID: {}, Carrier: {}", 
            event.getOrderId(), 
            event.getShippingCarrier());
        
        AnalyticsData data = analyticsData.getOrDefault("shipped_orders", new AnalyticsData());
        data.incrementCount();
        analyticsData.put("shipped_orders", data);
        
        log.info("Total orders shipped today: {}", data.getCount());
    }
    
    @EventListener
    public void trackPaymentProcessed(PaymentProcessedEvent event) {
        log.info("📊 Analytics: Payment processed - Order: {}, Status: {}, Amount: ${}", 
            event.getOrderId(), 
            event.getStatus(), 
            event.getAmount());
        
        String key = "payments_" + event.getStatus().toLowerCase();
        AnalyticsData data = analyticsData.getOrDefault(key, new AnalyticsData());
        data.incrementCount();
        data.addAmount(event.getAmount());
        analyticsData.put(key, data);
        
        logPaymentAnalytics();
    }
    
    private void logCurrentAnalytics() {
        AnalyticsData orderData = analyticsData.get("orders");
        if (orderData != null) {
            log.info("📈 Current Analytics - Total Orders: {}, Total Revenue: ${}", 
                orderData.getCount(), 
                orderData.getTotalAmount());
        }
    }
    
    private void logPaymentAnalytics() {
        AnalyticsData completed = analyticsData.get("payments_completed");
        AnalyticsData failed = analyticsData.get("payments_failed");
        
        if (completed != null || failed != null) {
            log.info("💰 Payment Analytics - Successful: {}, Failed: {}, Success Rate: {}%", 
                completed != null ? completed.getCount() : 0,
                failed != null ? failed.getCount() : 0,
                calculateSuccessRate(completed, failed));
        }
    }
    
    private double calculateSuccessRate(AnalyticsData completed, AnalyticsData failed) {
        if (completed == null && failed == null) return 0;
        int total = (completed != null ? completed.getCount() : 0) + 
                   (failed != null ? failed.getCount() : 0);
        if (total == 0) return 0;
        return ((double) (completed != null ? completed.getCount() : 0) / total) * 100;
    }
    
    // Inner class for analytics data
    private static class AnalyticsData {
        private int count = 0;
        private double totalAmount = 0.0;
        
        public void incrementCount() {
            count++;
        }
        
        public void addAmount(java.math.BigDecimal amount) {
            totalAmount += amount.doubleValue();
        }
        
        public int getCount() {
            return count;
        }
        
        public double getTotalAmount() {
            return totalAmount;
        }
    }
}
