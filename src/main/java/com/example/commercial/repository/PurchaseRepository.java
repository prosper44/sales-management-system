package com.example.commercial.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.commercial.demo.Purchase;

@Repository
public interface PurchaseRepository extends JpaRepository<Purchase, Long>{
    
}
