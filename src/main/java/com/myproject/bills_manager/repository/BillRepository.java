package com.myproject.bills_manager.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.myproject.bills_manager.entity.Bill;

public interface BillRepository extends JpaRepository<Bill, Long> {

    Optional<Bill> findByName(String name);
    
    boolean existsByName(String name);
    
    List<Bill> findAllByActiveTrue();
    
}
