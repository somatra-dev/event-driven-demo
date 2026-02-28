package co.istad.demo.event_driven.service.impl;

import java.util.UUID;

import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service;

import co.istad.demo.event_driven.domain.Payment;
import co.istad.demo.event_driven.domain.dto.payment.CreatePayment;
import co.istad.demo.event_driven.envent.PaymentProcessedEvent;
import co.istad.demo.event_driven.repository.PaymentRepository;
import co.istad.demo.event_driven.service.PaymentService;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Service
@RequiredArgsConstructor
@Slf4j
public class PaymentServiceImpl implements PaymentService {

    private final PaymentRepository paymentRepository;
    private final ApplicationEventPublisher eventPublisher;

    @Override
    @Transactional
    public Payment processPayment(CreatePayment createPayment) {
        log.info("Processing payment for order: {}", createPayment.getOrderId());

        Payment payment = new Payment();
        payment.setOrderId(createPayment.getOrderId());
        payment.setAmount(createPayment.getAmount());
        payment.setPaymentMethod(createPayment.getPaymentMethod());
        payment.setStatus(Payment.PaymentStatus.PROCESSING);

        // Simulate payment processing
        try {
            Thread.sleep(1000); // Simulate payment processing time

            // Simulate random success/failure
            boolean success = Math.random() > 0.2; // 80% success rate

            if (success) {
                payment.setStatus(Payment.PaymentStatus.COMPLETED);
                payment.setTransactionId("TXN_" + UUID.randomUUID().toString().substring(0, 8));
                log.info("Payment successful for order: {}", createPayment.getOrderId());
            } else {
                payment.setStatus(Payment.PaymentStatus.FAILED);
                log.warn("Payment failed for order: {}", createPayment.getOrderId());
            }

        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            payment.setStatus(Payment.PaymentStatus.FAILED);
        }

        Payment savedPayment = paymentRepository.save(payment);

        // Publish PaymentProcessedEvent
        PaymentProcessedEvent event = new PaymentProcessedEvent(
                savedPayment.getId(),
                savedPayment.getOrderId(),
                savedPayment.getAmount(),
                savedPayment.getStatus().name(),
                savedPayment.getPaymentMethod(),
                savedPayment.getTransactionId());

        eventPublisher.publishEvent(event);
        log.info("Published PaymentProcessedEvent for payment: {}", savedPayment.getId());

        return savedPayment;
    }

    @Override
    public Payment getPaymentByOrderId(String orderId) {
        return paymentRepository.findById(orderId)
                .orElseThrow(() -> new RuntimeException("Payment not found"));
    }

}
