package com.example.stockcontrol.dto.responsedto.products;

public record ResponseNetworkDevice(
    ResponseItem item,
    String assetId,
    String managementType,
    String portCount,
    String portSpeed,
    String macAddress,
    String firmwareVersion,
    String deviceType
) {

}
