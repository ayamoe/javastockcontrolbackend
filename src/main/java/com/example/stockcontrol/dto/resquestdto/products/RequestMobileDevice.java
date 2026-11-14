package com.example.stockcontrol.dto.resquestdto.products;

public record RequestMobileDevice(
    RequestItem item,
    String assetId,
    String deviceType,
    String operationSystem,
    String ram,
    String imei
)implements ProductRequest {

}
