package com.myproject.bills_manager.service.bill;

import java.util.List;

import org.springframework.stereotype.Service;

import com.myproject.bills_manager.dto.request.BillRequestDTO;
import com.myproject.bills_manager.dto.response.BillResponseDTO;
import com.myproject.bills_manager.entity.Bill;
import com.myproject.bills_manager.exception.BusinessException;
import com.myproject.bills_manager.exception.ResourceNotFoundException;
import com.myproject.bills_manager.mapper.BillMapper;
import com.myproject.bills_manager.repository.BillRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor

public class BillServiceImpl implements BillService {
    private final BillRepository billRepository;
    private final BillMapper billMapper;

    @Override
    public BillResponseDTO create(BillRequestDTO dto) {
        if (billRepository.existsByName(dto.getName())) {
            throw new BusinessException ("Bill with this name already exists");
        }

        Bill bill = billMapper.toEntity(dto);
        Bill saved = billRepository.save(bill);

        return billMapper.toResponseDTO(saved);
    }

    @Override
    public List<BillResponseDTO> findAll() {
        return billRepository.findAll()
                .stream()
                .map(billMapper::toResponseDTO)
                .toList();
    }

    @Override
    public BillResponseDTO findById(Long id) {
        Bill bill = billRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Bill not found"));

        return billMapper.toResponseDTO(bill);
    }

    @Override
    public void deactivate(Long id) {
        Bill bill = billRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Bill not found"));

        bill.setActive(false);
        billRepository.save(bill);
    }
}
