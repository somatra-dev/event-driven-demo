package co.istad.demo.event_driven.service;

import co.istad.demo.event_driven.domain.Payment;
import co.istad.demo.event_driven.domain.dto.payment.CreatePayment;

public interface PaymentService {

    Payment processPayment(CreatePayment createPayment);

    Payment getPaymentByOrderId(String orderId);
}
