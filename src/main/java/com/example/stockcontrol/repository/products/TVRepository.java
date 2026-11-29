package com.example.stockcontrol.repository.products;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.stockcontrol.entity.product.assetitem.TV;

public interface TVRepository extends  JpaRepository<TV,Integer>{

}
