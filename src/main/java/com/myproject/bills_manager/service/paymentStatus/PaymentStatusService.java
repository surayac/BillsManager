package com.myproject.bills_manager.service.paymentStatus;

import java.util.List;

import com.myproject.bills_manager.entity.PaymentStatus;

public interface PaymentStatusService {
    void markPayment(
            Long billId,
            Integer month,
            Integer year,
            Boolean paid);

    List<Long> getPaidBillsIds(Integer month, Integer year);

    List<PaymentStatus> getMonthlyStatus(Integer month, Integer year);

}
