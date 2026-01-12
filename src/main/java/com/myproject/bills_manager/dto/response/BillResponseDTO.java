package com.myproject.bills_manager.dto.response;

import lombok.Data;

@Data
public class BillResponseDTO {

    private Long id;
    private String name;
    private Integer dueDay;
    private Boolean active;
    
}
