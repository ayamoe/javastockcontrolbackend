package com.example.stockcontrol.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.stockcontrol.entity.Department;

public interface DepartmentRepository extends JpaRepository<Department, Integer> {

}
