package com.myproject.bills_manager.service.paymentStatus;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.stereotype.Service;

import com.myproject.bills_manager.entity.Bill;
import com.myproject.bills_manager.entity.PaymentStatus;
import com.myproject.bills_manager.exception.ResourceNotFoundException;
import com.myproject.bills_manager.repository.BillRepository;
import com.myproject.bills_manager.repository.PaymentStatusRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class PaymentStatusServiceImpl implements PaymentStatusService {

    private final PaymentStatusRepository paymentStatusRepository;
    private final BillRepository billRepository;

    @Override
    public void markPayment(Long billId, Integer month, Integer year, Boolean paid) {
        Bill bill = billRepository.findById(billId)
                .orElseThrow(() -> new ResourceNotFoundException("Bill not found"));

        PaymentStatus paymentStatus = paymentStatusRepository
                .findByBillIdAndMonthAndYear(billId, month, year)
                .orElseGet(() -> PaymentStatus.builder()
                        .bill(bill)
                        .month(month)
                        .year(year)
                        .build());

        paymentStatus.setPaid(paid);

        if (paid) {
            paymentStatus.setPaidAt(LocalDateTime.now());
        } else {
            paymentStatus.setPaidAt(null);
        }

        paymentStatusRepository.save(paymentStatus);
    }

    @Override
    public List<Long> getPaidBillsIds(Integer month, Integer year) {
        return paymentStatusRepository.findAllByMonthAndYear(month, year)
                .stream()
                .filter(PaymentStatus::getPaid)
                .map(ps -> ps.getBill().getId())
                .toList();
    }

    @Override
public List<PaymentStatus> getMonthlyStatus(Integer month, Integer year) {

    List<PaymentStatus> existingStatus =
            paymentStatusRepository.findAllByMonthAndYear(month, year);

    if (!existingStatus.isEmpty()) {
        return existingStatus;
    }

    List<Bill> activeBills = billRepository.findAllByActiveTrue();

    List<PaymentStatus> generatedStatus = activeBills.stream()
            .map(bill -> PaymentStatus.builder()
                    .bill(bill)
                    .month(month)
                    .year(year)
                    .paid(false)
                    .build()
            )
            .toList();

    return paymentStatusRepository.saveAll(generatedStatus);
}
    
}
