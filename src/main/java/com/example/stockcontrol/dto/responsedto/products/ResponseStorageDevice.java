package com.example.stockcontrol.dto.responsedto.products;


public record ResponseStorageDevice(ResponseItem item,
    String storageCapacity,
    String storageType,
    String driveHealth,
    String interfaceType) {

}
