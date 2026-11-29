package com.example.stockcontrol.entity.product;

import com.example.stockcontrol.entity.product.assetitem.ProductEntity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
public class ComputerParts extends ProductEntity {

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
    public int getId() {
    return id;
}

public void setId(int id) {
    this.id = id;
}

public String getPartType() {
    return partType;
}

public void setPartType(String partType) {
    this.partType = partType;
}

public String getCapacity() {
    return capacity;
}

public void setCapacity(String capacity) {
    this.capacity = capacity;
}

public String getInstallationStatus() {
    return installationStatus;
}

public void setInstallationStatus(String installationStatus) {
    this.installationStatus = installationStatus;
}

public Item getItem() {
    return item;
}

public void setItem(Item item) {
    this.item = item;
}
}