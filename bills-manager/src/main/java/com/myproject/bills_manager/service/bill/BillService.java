package com.myproject.bills_manager.service.bill;

import java.util.List;

import com.myproject.bills_manager.dto.request.BillRequestDTO;
import com.myproject.bills_manager.dto.response.BillResponseDTO;

public interface BillService {
 
BillResponseDTO create(BillRequestDTO dto);

List<BillResponseDTO> findAll();

BillResponseDTO findById(Long id);

void deactivate(Long id);
    
}
