package com.myproject.bills_manager.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.myproject.bills_manager.entity.PaymentStatus;

public interface PaymentStatusRepository extends JpaRepository<PaymentStatus, Long> {

    Optional<PaymentStatus> findByBillIdAndMonthAndYear(
            Long billId,
            Integer month,
            Integer year);

    List<PaymentStatus> findAllByMonthAndYear(
            Integer month,
            Integer year);
}
