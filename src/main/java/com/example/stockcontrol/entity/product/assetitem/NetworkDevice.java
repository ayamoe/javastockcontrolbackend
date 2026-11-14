
package com.example.stockcontrol.entity.product.assetitem;

import com.example.stockcontrol.entity.product.Item;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;

@Entity
public class NetworkDevice extends ProductEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    private String assetId;
    private String managementType;
    private String portCount;
    private String portSpeed;
    private String macAddress;
    private String firmwareVersion;
    private String deviceType;

    @OneToOne
    @JoinColumn(name = "item_id")
    private Item item;

    public NetworkDevice() {
    }

    public NetworkDevice(
        String assetId,
        String managementType,
        String portCount,
        String portSpeed,
        String macAddress,
        String firmwareVersion,
        String deviceType
    ) {
        this.assetId = assetId;
        this.managementType = managementType;
        this.portCount = portCount;
        this.portSpeed = portSpeed;
        this.macAddress = macAddress;
        this.firmwareVersion = firmwareVersion;
        this.deviceType = deviceType;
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

    public String getManagementType() {
        return managementType;
    }

    public void setManagementType(String managementType) {
        this.managementType = managementType;
    }

    public String getPortCount() {
        return portCount;
    }

    public void setPortCount(String portCount) {
        this.portCount = portCount;
    }

    public String getPortSpeed() {
        return portSpeed;
    }

    public void setPortSpeed(String portSpeed) {
        this.portSpeed = portSpeed;
    }

    public String getMacAddress() {
        return macAddress;
    }

    public void setMacAddress(String macAddress) {
        this.macAddress = macAddress;
    }

    public String getFirmwareVersion() {
        return firmwareVersion;
    }

    public void setFirmwareVersion(String firmwareVersion) {
        this.firmwareVersion = firmwareVersion;
    }

    public String getDeviceType() {
        return deviceType;
    }

    public void setDeviceType(String deviceType) {
        this.deviceType = deviceType;
    }

    public Item getItem() {
        return item;
    }

    public void setItem(Item item) {
        this.item = item;
    }
}
