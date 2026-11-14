package com.example.stockcontrol.dto.resquestdto.products;

public record RequestCCTV(
    RequestItem item,
    String assetId,
    String resolution,
    String type,
    String indoorOutdoor,
    String connectivity,
    String macAddress)implements ProductRequest {

}
