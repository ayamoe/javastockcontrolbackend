package com.example.stockcontrol.dto.resquestdto.products;

public record RequestComputerParts(RequestItem item,String partType,String capacity,String installedStatus) implements ProductRequest {

}
