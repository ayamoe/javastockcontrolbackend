package com.example.stockcontrol.repository.products;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.stockcontrol.entity.product.assetitem.Printer;

public interface PrinterRepository  extends JpaRepository<Printer, Integer>{

}
