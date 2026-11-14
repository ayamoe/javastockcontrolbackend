package com.example.stockcontrol.entity.product.assetitem;

import com.example.stockcontrol.entity.product.Item;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import lombok.Getter;
import lombok.Setter;
@Setter 
@Getter 
@Entity
public class Computer extends  ProductEntity{

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    private String assetId;
    private String hostName;
    private String ram;
    private String cpu;
    private String ssd;
    private String graphic;
    private String type;
    private String macAddress;
    private String screenSize;

    @OneToOne
    @JoinColumn(name = "item_id")
    private Item item;

    public Computer() {
    }
    public Computer(String assetId,String hostName,String ram, String cpu, String ssd,
                    String graphic, String type,String macAddress,String screenSize, Item item) {
        this.assetId=assetId;
        this.hostName=hostName;
        this.ram = ram;
        this.cpu = cpu;
        this.ssd = ssd;
        this.graphic = graphic;
        this.type = type;
        this.macAddress=macAddress;
        this.screenSize=screenSize;
        this.item = item;
        
    }
    public void setAssetId(String assetId) {
    this.assetId = assetId;
}

public void setHostName(String hostName) {
    this.hostName = hostName;
}

public void setRam(String ram) {
    this.ram = ram;
}

public void setCpu(String cpu) {
    this.cpu = cpu;
}

public void setSsd(String ssd) {
    this.ssd = ssd;
}

public void setGraphic(String graphic) {
    this.graphic = graphic;
}

public void setType(String type) {
    this.type = type;
}

public void setMacAddress(String macAddress) {
    this.macAddress = macAddress;
}

public void setScreenSize(String screenSize) {
    this.screenSize = screenSize;
}

public void setItem(Item item) {
    this.item = item;
}
public Item getItem(){
    return item;
}
public int getId() {
    return id;
}

public String getAssetId() {
    return assetId;
}

public String getHostName() {
    return hostName;
}

public String getRam() {
    return ram;
}

public String getCpu() {
    return cpu;
}

public String getSsd() {
    return ssd;
}

public String getGraphic() {
    return graphic;
}

public String getType() {
    return type;
}

public String getMacAddress() {
    return macAddress;
}

public String getScreenSize() {
    return screenSize;
}


}