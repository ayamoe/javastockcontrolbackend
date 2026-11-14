package com.example.stockcontrol.dto.responsedto.products;

import java.time.LocalDate;

public record  ResponseItem(
    String name,
    String sn,
    String model,
    String condition,
    String status,
    String warrantyexpiry,
    String remarks,
    LocalDate createDate) {
    
}
