package com.example.stockcontrol.dto;

public record RequestComputer(String name,
    String sn,
    int quantity,
    int ram,
    String cpu,
    String ssd,
    int graphic,
    String type) { 
}
