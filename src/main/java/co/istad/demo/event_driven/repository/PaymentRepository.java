package co.istad.demo.event_driven.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import co.istad.demo.event_driven.domain.Payment;

@Repository
public interface PaymentRepository extends JpaRepository<Payment, String> {

}
