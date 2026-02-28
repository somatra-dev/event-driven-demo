package co.istad.demo.event_driven.service.impl;

import java.time.LocalDateTime;

import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service;

import co.istad.demo.event_driven.domain.Order;
import co.istad.demo.event_driven.domain.dto.order.CreateOrder;
import co.istad.demo.event_driven.domain.dto.order.CreateShipOrder;
import co.istad.demo.event_driven.domain.dto.order.ReponseOrder;
import co.istad.demo.event_driven.envent.OrderCreateEvent;
import co.istad.demo.event_driven.envent.OrderShippedEvent;
import co.istad.demo.event_driven.repository.OrderRepository;
import co.istad.demo.event_driven.service.OrderService;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;


@Service
@RequiredArgsConstructor
@Slf4j
public class OrderServiceImpl implements OrderService{
    
    private final OrderRepository orderRepository;
    private final ApplicationEventPublisher publisher;
    
    @Override
    @Transactional
    public ReponseOrder createOrder(CreateOrder createOrder) {
         log.info("Creating order for customer: {}", createOrder.getCustomerName());
        
        Order order = new Order();
        order.setCustomerName(createOrder.getCustomerName());
        order.setCustomerEmail(createOrder.getCustomerEmail());
        order.setTotalAmount(createOrder.getTotalAmount());
        order.setShippingAddress(createOrder.getShippingAddress());
        order.setStatus(Order.OrderStatus.CREATED);
        
        Order savedOrder = orderRepository.save(order);
        
        // Publish OrderCreatedEvent
        OrderCreateEvent event = new OrderCreateEvent(
            savedOrder.getId(),
            savedOrder.getCustomerName(),
            savedOrder.getCustomerEmail(),
            savedOrder.getTotalAmount(),
            savedOrder.getShippingAddress(),
            savedOrder.getCreatedAt()
        );
        
        publisher.publishEvent(event);
        log.info("Published OrderCreatedEvent for order: {}", savedOrder.getId());
        
        return ReponseOrder.builder()
            .id(savedOrder.getId())
            .customerName(savedOrder.getCustomerName())
            .customerEmail(savedOrder.getCustomerEmail())
            .shippingAddress(savedOrder.getShippingAddress())
            .totalAmount(savedOrder.getTotalAmount())
            .status(savedOrder.getStatus().name())
            .build();
    }

    @Override
    @Transactional
    public Order shipOrder(String id, CreateShipOrder createShipOrder) {
         log.info("Shipping order: {}", id);
        
        Order order = orderRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Order not found"));
        
        order.setStatus(Order.OrderStatus.SHIPPED);
        orderRepository.save(order);
        
        // Publish OrderShippedEvent
        OrderShippedEvent event = new OrderShippedEvent(
            order.getId(),
            createShipOrder.getTrackingNumber(),
            createShipOrder.getShippingCarrier(),
            LocalDateTime.now(),
            LocalDateTime.now().plusDays(3)
        );
        
        publisher.publishEvent(event);
        log.info("Published OrderShippedEvent for order: {}", id);
        
        return order;
    }

    @Override
    public Order getOrderById(String orderId) {
        return orderRepository.findById(orderId)
            .orElseThrow(() -> new RuntimeException("Order not found"));
    }
    
}
