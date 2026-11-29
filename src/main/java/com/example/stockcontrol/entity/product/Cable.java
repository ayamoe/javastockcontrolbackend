package com.example.stockcontrol.entity.product;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
public class Cable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    private String cableType;

    private String cableCategory;

    private String length;

    private String lengthUnit;

    private String connectorType;
    private Boolean shielded;
    private String color;
    private int quantity;


    public Cable() {
    }

    public Cable(
        String cableType,
        String cableCategory,
        String length,
        String  lengthUnit,
        String connectorType,
        Boolean shielded,
        String color,
        int quantity
    ) {
        this.cableType = cableType;
        this.connectorType = connectorType;
        this.length = length;
        this.cableCategory=cableCategory;
        this.lengthUnit=lengthUnit;
        this.shielded=shielded;
        this.color=color;
        this.quantity=quantity;
    }
}