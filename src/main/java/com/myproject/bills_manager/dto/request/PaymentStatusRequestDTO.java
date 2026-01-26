package com.myproject.bills_manager.dto.request;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class PaymentStatusRequestDTO {

    @NotNull
    private Long billId;

    @NotNull @Min(1) @Max(12)
    private Integer month;

    @NotNull
    private Integer year;
    
    @NotNull
    private Boolean paid;
    
}
