package com.example.stockcontrol.dto.responsedto.products;
public record ResponseServer(
    ResponseItem item,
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
) {

}
