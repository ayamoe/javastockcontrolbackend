package com.example.stockcontrol.dto.resquestdto.products;

public record RequestNetworkDevice(RequestItem item,
    String assetId,
    String managementType,
    String portCount,
    String portSpeed,
    String macAddress,
    String firmwareVersion,
    String deviceType
) implements ProductRequest{
     
}
