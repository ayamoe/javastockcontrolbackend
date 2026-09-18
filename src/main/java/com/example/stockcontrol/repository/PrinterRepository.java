package com.example.stockcontrol.repository;
import org.springframework.data.jpa.repository.JpaRepository;

import com.example.stockcontrol.entity.Printer;

public interface PrinterRepository extends JpaRepository<Printer, Integer> {

}
