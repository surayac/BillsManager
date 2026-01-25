package com.myproject.bills_manager.dto.request;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class BillRequestDTO {
    @NotBlank (message = "Field is mandatory")
    private String name;

    @NotNull (message = "Field is mandatory and should be a number between 1 and 31") @Min(1) @Max(31)
    private Integer dueDay;
    
}
