package com.myproject.bills_manager.dto.response;

import java.time.LocalDateTime;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class PaymentStatusResponseDTO {
    
    private Long billId;
    private String billName;

    private Integer dueDay;

    private Integer month;
    private Integer year;

    private Boolean paid;
    private LocalDateTime paidAt;
}
