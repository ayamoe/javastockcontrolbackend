package com.example.stockcontrol.dto.resquestdto.products;

import java.time.LocalDate;

public record  RequestItem(
    String name,
    String sn,
    String model,
    String condition,
    String status,
    String warrantyexpiry,
    String remarks,
    LocalDate createDate) {
    
}
