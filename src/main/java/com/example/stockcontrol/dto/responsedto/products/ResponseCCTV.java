package com.example.stockcontrol.dto.responsedto.products;

public record ResponseCCTV(
    ResponseItem item,
    String assetId,
    String resolution,
    String type,
    String indoorOutdoor,
    String connectivity,
    String macAddress) {

}
