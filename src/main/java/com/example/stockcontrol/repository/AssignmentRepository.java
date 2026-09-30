package com.example.stockcontrol.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.stockcontrol.entity.Assignment;

public interface AssignmentRepository extends JpaRepository<Assignment, Integer> {

}
