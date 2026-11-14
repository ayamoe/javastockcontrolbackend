package com.example.stockcontrol.repository.products;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.stockcontrol.entity.product.assetitem.Server;



public interface ServerRepositroy extends JpaRepository<Server, Integer> {

}
