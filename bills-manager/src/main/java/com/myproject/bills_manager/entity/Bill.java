package com.myproject.bills_manager.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name="bills")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder

public class Bill {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true, length = 100)
    private String name;

    @Column(name="due_day", nullable = false)
    private Integer dueDay;
    
    @Builder.Default
    @Column(nullable = false)
    private Boolean active = true;    
    
}
