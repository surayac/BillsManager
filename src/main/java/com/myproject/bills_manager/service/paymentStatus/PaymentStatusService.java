package com.myproject.bills_manager.service.paymentStatus;

import java.util.List;

public interface PaymentStatusService {
    void markPayment(
            Long billId,
            Integer month,
            Integer year,
            Boolean paid);

    List<Long> getPaidBillsIds(Integer month, Integer year);
}
