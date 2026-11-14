
package com.example.stockcontrol.entity.product.assetitem;

import com.example.stockcontrol.entity.product.Item;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;

@Entity
public class Server extends ProductEntity{

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int Id;

    private String assetId;
    private String serverType;
    private String cpu;
    private int cpuCount;
    private String ram;
    private String storageCapacity;
    private String raidType;
    private String operatingSystem;
    private String ipAddress;
    private String hostName;
    @OneToOne 
    @JoinColumn(name = "item_id")
    private Item item;

    public Server() {
    }

    public Server(
        String assetId,
        String serverType,
        String cpu,
        int cpuCount,
        String ram,
        String storageCapacity,
        String raidType,
        String operatingSystem,
        String ipAddress,
        String hostName
    ) {
        this.assetId = assetId;
        this.serverType = serverType;
        this.cpu = cpu;
        this.cpuCount = cpuCount;
        this.ram = ram;
        this.storageCapacity = storageCapacity;
        this.raidType = raidType;
        this.operatingSystem = operatingSystem;
        this.ipAddress = ipAddress;
        this.hostName = hostName;
    }

    public int getId() {
        return Id;
    }

    public void setId(int Id) {
        this.Id = Id;
    }

    public String getAssetId() {
        return assetId;
    }

    public void setAssetId(String assetId) {
        this.assetId = assetId;
    }

    public String getServerType() {
        return serverType;
    }

    public void setServerType(String serverType) {
        this.serverType = serverType;
    }

    public String getCpu() {
        return cpu;
    }

    public void setCpu(String cpu) {
        this.cpu = cpu;
    }

    public int getCpuCount() {
        return cpuCount;
    }

    public void setCpuCount(int cpuCount) {
        this.cpuCount = cpuCount;
    }

    public String getRam() {
        return ram;
    }

    public void setRam(String ram) {
        this.ram = ram;
    }

    public String getStorageCapacity() {
        return storageCapacity;
    }

    public void setStorageCapacity(String storageCapacity) {
        this.storageCapacity = storageCapacity;
    }

    public String getRaidType() {
        return raidType;
    }

    public void setRaidType(String raidType) {
        this.raidType = raidType;
    }

    public String getOperatingSystem() {
        return operatingSystem;
    }

    public void setOperatingSystem(String operatingSystem) {
        this.operatingSystem = operatingSystem;
    }

    public String getIpAddress() {
        return ipAddress;
    }

    public void setIpAddress(String ipAddress) {
        this.ipAddress = ipAddress;
    }

    public String getHostName() {
        return hostName;
    }

    public void setHostName(String hostName) {
        this.hostName = hostName;
    } public Item getItem() {
        return item;
    }

    public void setItem(Item item) {
        this.item = item;
    }
}
