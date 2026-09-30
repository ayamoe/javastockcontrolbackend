package com.example.stockcontrol.repository;



import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.example.stockcontrol.entity.Permission;

public interface PermissionsRepository extends JpaRepository<Permission, Integer> {
        @Query("""
                SELECT i.status, COUNT(p)
                FROM Printer p
                JOIN p.item i
                GROUP BY i.status
                """)
                List<Object[]> countByStatus();
        Optional <Permission> findByName(String name);
}
