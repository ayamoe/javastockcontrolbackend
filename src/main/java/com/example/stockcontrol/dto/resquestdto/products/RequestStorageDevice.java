package com.example.stockcontrol.dto.resquestdto.products;

public record RequestStorageDevice(
    RequestItem item,
    String storageCapacity,
    String storageType,
    String driveHealth,
    String interfaceType
) implements ProductRequest{

}
