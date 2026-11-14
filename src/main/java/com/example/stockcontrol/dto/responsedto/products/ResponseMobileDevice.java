package com.example.stockcontrol.dto.responsedto.products;

public record ResponseMobileDevice(
    ResponseItem item,
    String assetId,
    String deviceType,
    String operationSystem,
    String ram,
    String imei
) {

}
