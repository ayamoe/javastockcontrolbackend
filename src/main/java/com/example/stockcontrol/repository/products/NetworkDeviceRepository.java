package com.example.stockcontrol.repository.products;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.stockcontrol.entity.product.assetitem.NetworkDevice;



public interface NetworkDeviceRepository extends JpaRepository<NetworkDevice, Integer>{

}
