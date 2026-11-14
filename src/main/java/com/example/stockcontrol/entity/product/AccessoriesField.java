
package com.example.stockcontrol.entity.product;

import com.example.stockcontrol.entity.product.assetitem.ProductEntity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;

import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter

public class AccessoriesField extends ProductEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int Id;

    private String accessoryType;
    private String connectionType;
    private Boolean wiredType;
    private String compatibleDevice;

    @OneToOne
    @JoinColumn(name = "item_id")
    private Item item;
    
    public AccessoriesField(){
    }

    public AccessoriesField(
            String accessoryType,
            String connectionType,
            Boolean wiredType,
            String compatibleDevice,
            Item item) {

        this.accessoryType = accessoryType;
        this.connectionType = connectionType;
        this.wiredType = wiredType;
        this.compatibleDevice = compatibleDevice;
        this.item = item;
    }

    // Getter and Setter for Id
    public int getId() {
        return Id;
    }

    public void setId(int Id) {
        this.Id = Id;
    }

    // Getter and Setter for accessoryType
    public String getAccessoryType() {
        return accessoryType;
    }

    public void setAccessoryType(String accessoryType) {
        this.accessoryType = accessoryType;
    }

    // Getter and Setter for connectionType
    public String getConnectionType() {
        return connectionType;
    }

    public void setConnectionType(String connectionType) {
        this.connectionType = connectionType;
    }

    // Getter and Setter for wiredType
    public Boolean getWiredType() {
        return wiredType;
    }

    public void setWiredType(Boolean wiredType) {
        this.wiredType = wiredType;
    }

    // Getter and Setter for compatibleDevice
    public String getCompatibleDevice() {
        return compatibleDevice;
    }

    public void setCompatibleDevice(String compatibleDevice) {
        this.compatibleDevice = compatibleDevice;
    }

    // Getter and Setter for item
    public Item getItem() {
        return item;
    }

    public void setItem(Item item) {
        this.item = item;
    }
}
