package com.example.stockcontrol.dto.resquestdto.products;

public record RequestCable(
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
