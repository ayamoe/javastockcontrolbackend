package com.example.stockcontrol.dto;

public record RequestComputer(
    RequestItem item,
    int ram,
    String cpu,
    String ssd,
    int graphic,
    String type) { 
}
