package com.example.stockcontrol.dto.responsedto.products;

public record ResponseNVRDVR(
    ResponseItem item,
    String assetId,
    int channelCapacity,
    String hddCapacity,
    int hddCount,
    int netWorkPort,
    String brand
) {

}
