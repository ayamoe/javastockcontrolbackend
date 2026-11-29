package com.example.stockcontrol.entity.product.assetitem;

import com.example.stockcontrol.entity.product.Item;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
public class TV extends ProductEntity{

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    private String assetId;
    private Double screenSize;

    private String resolution;

    private Integer hdmiPorts;

    private Integer usbPorts;

    private Boolean wifiSupported;

    private Integer powerConsumption;

    @OneToOne
    @JoinColumn(name = "item_id", unique = true)
    private Item item;

    public TV() {
    }

    public TV(
        Double screenSize,
        String resolution,
        Integer hdmiPorts,
        Integer usbPorts,
        Boolean wifiSupported,
        Integer powerConsumption,
        Item item
    ) {
        this.screenSize = screenSize;
        this.resolution = resolution;
        this.hdmiPorts = hdmiPorts;
        this.usbPorts = usbPorts;
        this.wifiSupported = wifiSupported;
        this.powerConsumption = powerConsumption;
        this.item = item;
    }
}