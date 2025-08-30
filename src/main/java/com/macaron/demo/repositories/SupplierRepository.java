package com.macaron.demo.repositories;

import com.macaron.demo.Models.Supplier;
import org.springframework.data.jpa.repository.JpaRepository;
;

public interface SupplierRepository extends JpaRepository <Supplier, Integer> {
}
