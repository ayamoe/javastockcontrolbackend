package com.example.stockcontrol.dto.responsedto.products;

public record ResponsePABX(
    ResponseItem item,
    String assetId,
    String extNumber
) {

}
