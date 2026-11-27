package com.ofds.repository;
import com.ofds.model.*;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.*;
public interface PaymentRepository extends JpaRepository<Payment,Long> { Optional<Payment> findByOrderId(Long orderId); }
