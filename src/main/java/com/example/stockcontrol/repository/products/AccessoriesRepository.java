package com.example.stockcontrol.repository.products;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.stockcontrol.entity.product.AccessoriesField;

public interface AccessoriesRepository extends JpaRepository<AccessoriesField, Integer>{

}
