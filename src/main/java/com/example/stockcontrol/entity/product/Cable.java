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

    private String connectorType;

    private String cableLength;

    private String cableVersion;

    private String compatibleDevice;


    public Cable() {
    }

    public Cable(
        String cableType,
        String connectorType,
        String cableLength,
        String cableVersion,
        String compatibleDevice,
        Item item
    ) {
        this.cableType = cableType;
        this.connectorType = connectorType;
        this.cableLength = cableLength;
        this.cableVersion = cableVersion;
        this.compatibleDevice = compatibleDevice;
    }
}