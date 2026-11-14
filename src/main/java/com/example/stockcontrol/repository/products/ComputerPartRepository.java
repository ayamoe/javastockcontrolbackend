package com.example.stockcontrol.repository.products;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.stockcontrol.entity.product.ComputerParts;

public interface ComputerPartRepository extends JpaRepository<ComputerParts, Integer>{

}
