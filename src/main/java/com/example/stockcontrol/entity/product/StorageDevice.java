package com.example.stockcontrol.entity.product;

import com.example.stockcontrol.entity.product.assetitem.ProductEntity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
public class StorageDevice extends ProductEntity{

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    private Integer storageCapacity;

    private String storageType;

    private String driveHealth;

    private String interfaceType;

    @OneToOne
    @JoinColumn(name = "item_id", unique = true)
    private Item item;

    public StorageDevice() {
    }

    public StorageDevice(
        Integer storageCapacity,
        String storageType,
        String driveHealth,
        String interfaceType,
        Item item
    ) {
        this.storageCapacity = storageCapacity;
        this.storageType = storageType;
        this.driveHealth = driveHealth;
        this.interfaceType = interfaceType;
        this.item = item;
    }
}