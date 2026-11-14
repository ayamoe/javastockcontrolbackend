package com.example.stockcontrol.repository.products;


import org.springframework.data.jpa.repository.JpaRepository;

import com.example.stockcontrol.entity.product.assetitem.MobileDevice;


public interface MobileDeviceRepository  extends JpaRepository<MobileDevice, Integer>{

}
