package com.example.stockcontrol.repository.products;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.stockcontrol.entity.product.assetitem.Monitor;

public interface MonitorRepository extends JpaRepository<Monitor, Integer>{

}
