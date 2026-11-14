package com.example.stockcontrol.dto.responsedto.products;
public record  ResponseUps (
    ResponseItem item,
    String assetId,
    int capacityVA,
    int capacityWatt,
    int batteryCount,
    String batteryCapacity,
    int backTime){
    
}
