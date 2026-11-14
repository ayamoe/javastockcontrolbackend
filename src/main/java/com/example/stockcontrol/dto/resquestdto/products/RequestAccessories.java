package com.example.stockcontrol.dto.resquestdto.products;

public record RequestAccessories (RequestItem item,String accessoryType,String connectionType,Boolean WiredWireless,String compatibaleDevice) implements ProductRequest {

}
