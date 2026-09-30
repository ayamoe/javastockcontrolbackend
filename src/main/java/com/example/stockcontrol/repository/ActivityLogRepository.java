package com.example.stockcontrol.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.stockcontrol.entity.ActivityLog;

public interface ActivityLogRepository extends  JpaRepository<ActivityLog, Integer> {

}
