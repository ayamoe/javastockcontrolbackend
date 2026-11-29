package com.example.stockcontrol.dto.responsedto.products;


public record ResponseStorageDevice(ResponseItem item,
    int storageCapacity,
    String storageType,
    String driveHealth,
    String interfaceType) {

}
