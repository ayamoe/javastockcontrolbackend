package com.example.stockcontrol.entity.product;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
public class ITtools {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    private String name;

    private String toolType;

    private String model;

    private String toolCondition;

    private Integer quantity;


    public ITtools() {
    }

    public ITtools(
        String name,
        String toolType,
        String model,
        String toolCondition,
        Integer quantity
    
    ) {
        this.name = name;
        this.toolType = toolType;
        this.model = model;
        this.toolCondition = toolCondition;
        this.quantity = quantity;

    }
}