package com.example.stockcontrol.entity.product;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
public class ComputerParts {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    private String partType;

    private String capacity;

    private String installationStatus;

    @OneToOne
    @JoinColumn(name = "item_id", unique = true)
    private Item item;

    public ComputerParts() {
    }

    public ComputerParts(
        String partType,
        String capacity,
        String installationStatus,
        Item item
    ) {
        this.partType = partType;
        this.capacity = capacity;
        this.installationStatus = installationStatus;
        this.item = item;
    }
}