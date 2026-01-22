package com.myproject.bills_manager.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import com.myproject.bills_manager.dto.request.BillRequestDTO;
import com.myproject.bills_manager.dto.response.BillResponseDTO;
import com.myproject.bills_manager.entity.Bill;

@Mapper(componentModel = "spring")
public interface BillMapper {
    
    BillResponseDTO toResponseDTO(Bill bill);

    @Mapping (target = "id", ignore = true)
    @Mapping (target = "active", ignore = true)
    Bill toEntity(BillRequestDTO dto);
    
}
