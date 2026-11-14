package com.example.stockcontrol.dto.responsedto.products;

public record ResponseComputer(
    ResponseItem item,
    String assetId,
    String hostName,
    String ram,
    String cpu,
    String ssd,
    String graphic,
    String type,
    String macAddress,
    String screenSize) { 
}
