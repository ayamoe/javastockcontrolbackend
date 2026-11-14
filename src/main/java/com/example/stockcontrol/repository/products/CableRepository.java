package com.example.stockcontrol.repository.products;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.stockcontrol.entity.product.Cable;

public interface CableRepository extends JpaRepository<Cable, Integer> {

}
