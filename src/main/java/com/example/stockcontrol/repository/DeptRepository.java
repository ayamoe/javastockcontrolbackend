package com.example.stockcontrol.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.stockcontrol.entity.Department;

public interface DeptRepository extends JpaRepository<Department, Integer> {

}
