package com.example.stockcontrol.dto.resquestdto.products;

public record RequestServer(
    RequestItem item,
    String assetId,
    String serverType,
    String cpu,
    int cpuCount,
    String ram,
    String storageCapacity,
    String raidType,
    String operatingSystem,
    String ipAddress,
    String hostName
)implements ProductRequest {

}
