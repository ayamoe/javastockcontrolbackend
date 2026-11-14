package com.example.stockcontrol.dto.responsedto.products;

public record  ResponsePrinter (
    ResponseItem item,
    String assetId,
    String printTechnology,
    String printerType,
    String colorType,
    String connectivity,
    String inkModel,
    int pageCount ) {
    
}
