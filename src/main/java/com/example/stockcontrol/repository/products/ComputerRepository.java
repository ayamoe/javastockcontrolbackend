package com.example.stockcontrol.repository.products;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.stockcontrol.entity.product.assetitem.Computer;

public interface ComputerRepository extends JpaRepository<Computer, Integer> {
}