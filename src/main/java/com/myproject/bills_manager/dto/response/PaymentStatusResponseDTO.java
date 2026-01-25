package com.myproject.bills_manager.dto.response;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class PaymentStatusResponseDTO {
    
    private Long billId;
    private String billName;

    private Integer month;
    private Integer year;

    private Boolean paid;
}
