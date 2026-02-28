package co.istad.demo.event_driven.service;

import co.istad.demo.event_driven.domain.Order;
import co.istad.demo.event_driven.domain.dto.order.CreateOrder;
import co.istad.demo.event_driven.domain.dto.order.CreateShipOrder;
import co.istad.demo.event_driven.domain.dto.order.ReponseOrder;

public interface OrderService {

    ReponseOrder createOrder(CreateOrder createOrder);

    Order shipOrder(String id, CreateShipOrder createShipOrder);

    Order getOrderById(String orderId);    
}
