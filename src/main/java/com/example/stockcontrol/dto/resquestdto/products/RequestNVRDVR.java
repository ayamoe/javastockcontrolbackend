package com.example.stockcontrol.dto.resquestdto.products;

public record RequestNVRDVR(
    RequestItem item,
    String channelCapacity,
    String hddCapacity,
    String hddCount,
    String netWorkPort,
    String brand
) implements  ProductRequest{

}
