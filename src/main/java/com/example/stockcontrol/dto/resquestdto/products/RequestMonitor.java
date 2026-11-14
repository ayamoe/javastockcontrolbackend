package com.example.stockcontrol.dto.resquestdto.products;

public record RequestMonitor(
    RequestItem item,
    String assetId,
    String screenSize,
    String resolution,
    String port)implements ProductRequest {

}
