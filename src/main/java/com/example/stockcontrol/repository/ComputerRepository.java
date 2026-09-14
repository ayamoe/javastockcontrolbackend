package com.example.stockcontrol.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.stockcontrol.entity.Computer;

public interface ComputerRepository extends JpaRepository<Computer, Integer> {
}