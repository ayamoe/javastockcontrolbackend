package com.example.stockcontrol.dto.resquestdto.products;

public record RequestPABX(
    RequestItem item,
    String assetId,
    String extNumber
) implements  ProductRequest{

}
