package com.example.stockcontrol.dto.resquestdto.products;

public record RequestComputer(
    RequestItem item,
    String assetId,
    String hostName,
    String ram,
    String cpu,
    String ssd,
    String graphic,
    String type,
    String macAddress,
    String screenSize)implements ProductRequest { 
}
