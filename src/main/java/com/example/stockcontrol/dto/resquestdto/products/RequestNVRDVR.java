package com.example.stockcontrol.dto.resquestdto.products;

public record RequestNVRDVR(
    RequestItem item,
    String assetId,
    int channelCapacity,
    String hddCapacity,
    int hddCount,
    int netWorkPort,
    String brand
) implements  ProductRequest{

}
