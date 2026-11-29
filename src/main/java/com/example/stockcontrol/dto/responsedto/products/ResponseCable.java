package com.example.stockcontrol.dto.responsedto.products;

public record ResponseCable(
    String cableType,
    String cableCategory,
    String length,
    String lengthUnit,
    String connectorType,
    Boolean shielded,
    String color,
    int quantity
) {

}
