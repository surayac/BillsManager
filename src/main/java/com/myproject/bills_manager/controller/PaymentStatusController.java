package com.myproject.bills_manager.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.myproject.bills_manager.dto.request.PaymentStatusRequestDTO;
import com.myproject.bills_manager.dto.response.PaymentStatusResponseDTO;
import com.myproject.bills_manager.mapper.PaymentStatusMapper;
import com.myproject.bills_manager.service.paymentStatus.PaymentStatusService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/payments")
@RequiredArgsConstructor
public class PaymentStatusController {

    private final PaymentStatusService paymentStatusService;
    private final PaymentStatusMapper paymentStatusMapper;

    @PostMapping
    public ResponseEntity<Void> markPayment(
            @RequestBody @Valid PaymentStatusRequestDTO dto) {

        paymentStatusService.markPayment(
                dto.getBillId(),
                dto.getMonth(),
                dto.getYear(),
                dto.getPaid());

        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }

    @GetMapping("/paid")
    public ResponseEntity<List<Long>> getPaidBills(
            @RequestParam Integer month,
            @RequestParam Integer year) {

        return ResponseEntity.ok(
                paymentStatusService.getPaidBillsIds(month, year));
    }

    @GetMapping
    public ResponseEntity<List<PaymentStatusResponseDTO>> getMonthlyStatus(
            @RequestParam Integer month,
            @RequestParam Integer year) {

        List<PaymentStatusResponseDTO> response = paymentStatusService
                .getMonthlyStatus(month, year)
                .stream()
                .map(paymentStatusMapper::toResponseDTO)
                .toList();

        return ResponseEntity.ok(response);
    }
}
