package com.myproject.bills_manager.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import com.myproject.bills_manager.dto.response.PaymentStatusResponseDTO;
import com.myproject.bills_manager.entity.PaymentStatus;

@Mapper(componentModel = "spring")
public interface PaymentStatusMapper {

    @Mapping(source = "bill.id", target = "billId")
    @Mapping(source = "bill.name", target = "billName")
    @Mapping(source = "bill.dueDay", target = "dueDay")
    PaymentStatusResponseDTO toResponseDTO(PaymentStatus entity);
}