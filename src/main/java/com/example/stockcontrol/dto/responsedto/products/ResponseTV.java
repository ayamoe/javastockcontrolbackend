package com.example.stockcontrol.dto.responsedto.products;

public record ResponseTV(
     ResponseItem item,
     String assetId,
    Double screenSize,
    String resolution,
    int hdmiPorts,
    int usbPorts,
    Boolean wifiSupported,
    int powerConsumption
) {

}
