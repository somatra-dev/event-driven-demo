package co.istad.demo.event_driven.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import co.istad.demo.event_driven.domain.Order;
import co.istad.demo.event_driven.domain.dto.order.CreateOrder;
import co.istad.demo.event_driven.domain.dto.order.CreateShipOrder;
import co.istad.demo.event_driven.domain.dto.order.ReponseOrder;
import co.istad.demo.event_driven.service.OrderService;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/orders")
@RequiredArgsConstructor
public class OrderController {

    private final OrderService orderService;


    @PostMapping
    public ResponseEntity<ReponseOrder> createOrder(
            @RequestBody CreateOrder createOrder) {

        return ResponseEntity.status(HttpStatus.CREATED).body(orderService.createOrder(createOrder));
    }
    
    @PostMapping("/{id}/ship")
    public ResponseEntity<Order> shipOrder(
            @RequestBody CreateShipOrder createShipOrder, @PathVariable String id) {
        
        Order order = orderService.shipOrder(id, createShipOrder);
        return ResponseEntity.ok(order);
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<Order> getOrder(@PathVariable String id) {
        
        return ResponseEntity.ok(orderService.getOrderById(id));
    }
}
