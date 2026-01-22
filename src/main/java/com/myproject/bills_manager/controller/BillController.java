package com.myproject.bills_manager.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.myproject.bills_manager.dto.request.BillRequestDTO;
import com.myproject.bills_manager.dto.response.BillResponseDTO;
import com.myproject.bills_manager.service.bill.BillService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/bills")
@RequiredArgsConstructor

public class BillController {

    private final BillService billService;

    @PostMapping
    public ResponseEntity<BillResponseDTO> create(
            @RequestBody @Valid BillRequestDTO dto
    ) {
        BillResponseDTO response = billService.create(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping
    public ResponseEntity<List<BillResponseDTO>> findAll() {
        return ResponseEntity.ok(billService.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<BillResponseDTO> findById(@PathVariable Long id) {
        return ResponseEntity.ok(billService.findById(id));
    }

    @PatchMapping("/{id}/deactivate")
    public ResponseEntity<Void> deactivate(@PathVariable Long id) {
        billService.deactivate(id);
        return ResponseEntity.noContent().build();
    }
}
