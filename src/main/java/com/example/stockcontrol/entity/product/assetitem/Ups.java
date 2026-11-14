
package com.example.stockcontrol.entity.product.assetitem;

import com.example.stockcontrol.entity.product.Item;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;

@Entity
public class Ups  extends  ProductEntity{

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    private String assetId;
    private int capacityVA;
    private int capacityWatt;
    private int batteryCount;
    private String batteryCapacity;
    private int backupTime;

    @OneToOne
    @JoinColumn(name = "item_id")
    private Item item;

    public Ups() {
    }

    public Ups(
        String assetId,
        Integer capacityVA,
        Integer capacityWatt,
        Integer batteryCount,
        String batteryCapacity,
        Integer backupTime,
        Item item
    ) {
        this.assetId = assetId;
        this.capacityVA = capacityVA;
        this.capacityWatt = capacityWatt;
        this.batteryCount = batteryCount;
        this.batteryCapacity = batteryCapacity;
        this.backupTime = backupTime;
        this.item = item;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getAssetId() {
        return assetId;
    }

    public void setAssetId(String assetId) {
        this.assetId = assetId;
    }

    public int getCapacityVA() {
        return capacityVA;
    }

    public void setCapacityVA(int capacityVA) {
        this.capacityVA = capacityVA;
    }

    public int getCapacityWatt() {
        return capacityWatt;
    }

    public void setCapacityWatt(int capacityWatt) {
        this.capacityWatt = capacityWatt;
    }

    public int getBatteryCount() {
        return batteryCount;
    }

    public void setBatteryCount(int batteryCount) {
        this.batteryCount = batteryCount;
    }

    public String getBatteryCapacity() {
        return batteryCapacity;
    }

    public void setBatteryCapacity(String batteryCapacity) {
        this.batteryCapacity = batteryCapacity;
    }

    public int getBackupTime() {
        return backupTime;
    }

    public void setBackupTime(int backupTime) {
        this.backupTime = backupTime;
    }

    public Item getItem() {
        return item;
    }

    public void setItem(Item item) {
        this.item = item;
    }
}
