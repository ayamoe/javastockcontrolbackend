package com.example.stockcontrol.repository.products;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.example.stockcontrol.entity.product.Item;

public interface ItemRepository extends JpaRepository<Item, Long> {

   @Query(value = """
        SELECT 'COMPUTER' AS product, i.status, COUNT(*) AS total
        FROM computer c
        JOIN item i ON c.item_id = i.id
        GROUP BY i.status

        UNION ALL

        SELECT 'PRINTER', i.status, COUNT(*)
        FROM printer p
        JOIN item i ON p.item_id = i.id
        GROUP BY i.status

        UNION ALL

        SELECT 'MONITOR', i.status, COUNT(*)
        FROM monitor m
        JOIN item i ON m.item_id = i.id
        GROUP BY i.status

        UNION ALL

        SELECT 'CCTV', i.status, COUNT(*)
        FROM cctv c
        JOIN item i ON c.item_id = i.id
        GROUP BY i.status

        UNION ALL

        SELECT 'UPS', i.status, COUNT(*)
        FROM ups u
        JOIN item i ON u.item_id = i.id
        GROUP BY i.status
        """, nativeQuery = true)
        List<Object[]> getProductStatusCount();


}