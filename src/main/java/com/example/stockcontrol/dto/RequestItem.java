package com.example.stockcontrol.dto;

public record  RequestItem(
    String itemId,
    String name,
    String sn,
    int quantity,
    String status ) {
    
}
