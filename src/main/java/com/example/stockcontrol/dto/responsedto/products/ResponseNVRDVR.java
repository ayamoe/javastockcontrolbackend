package com.example.stockcontrol.dto.responsedto.products;

public record ResponseNVRDVR(
    ResponseItem item,
    String channelCapacity,
    String hddCapacity,
    String hddCount,
    String netWorkPort,
    String brand
) {

}
