package com.example.stockcontrol.dto.resquestdto.products;

public record  RequestUps (
    RequestItem item,
    String assetId,
    int capacityVA,
    int capacityWatt,
    int batteryCount,
    String batteryCapacity,
    int backTime)implements ProductRequest{
    
}
