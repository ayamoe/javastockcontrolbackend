package com.example.stockcontrol.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.stockcontrol.entity.Monitor;

public interface MonitorRepository extends JpaRepository<Monitor, Integer>{

}
