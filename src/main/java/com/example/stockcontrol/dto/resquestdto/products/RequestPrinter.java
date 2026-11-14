package com.example.stockcontrol.dto.resquestdto.products;

public record  RequestPrinter (
    RequestItem item,
    String assetId,
    String printTechnology,
    String printerType,
    String colorType,
    String connectivity,
    String inkModel,
    int pageCount )implements ProductRequest {
    
}
