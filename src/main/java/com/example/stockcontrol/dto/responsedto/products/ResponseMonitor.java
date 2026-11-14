package com.example.stockcontrol.dto.responsedto.products;
public record ResponseMonitor(
    ResponseItem item,
    String assetId,
    String screenSize,
    String resolution,
    String port) {

}
