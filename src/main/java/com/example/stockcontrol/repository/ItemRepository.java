package com.example.stockcontrol.repository;
import org.springframework.data.jpa.repository.JpaRepository;

import com.example.stockcontrol.entity.Item;

public interface ItemRepository extends JpaRepository <Item, Long> {

}
