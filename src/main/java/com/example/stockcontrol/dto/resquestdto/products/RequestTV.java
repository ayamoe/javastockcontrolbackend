package com.example.stockcontrol.dto.resquestdto.products;

public record RequestTV(
    RequestItem item,
    String assetId,
    Double screenSize,
    String resolution,
    int hdmiPorts,
    int usbPorts,
    Boolean wifiSupported,
    int powerConsumption) implements ProductRequest {

}
