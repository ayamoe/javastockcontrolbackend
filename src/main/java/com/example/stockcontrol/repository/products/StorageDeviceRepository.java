package com.example.stockcontrol.repository.products;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.stockcontrol.entity.product.StorageDevice;

public interface StorageDeviceRepository extends JpaRepository<StorageDevice, Integer> {

}
