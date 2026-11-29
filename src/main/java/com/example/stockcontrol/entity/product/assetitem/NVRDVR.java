
package com.example.stockcontrol.entity.product.assetitem;

import com.example.stockcontrol.entity.product.Item;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;

@Entity
public class NVRDVR extends ProductEntity{

    @Id
    @GeneratedValue
    private int id;

    private String assetId;
    private int channelCapacity;
    private String hddCapacity;
    private int hddCount;
    private int netWorkPort;
    private String brand;
    @OneToOne 
    @JoinColumn (name = "item_id")
    private Item item;
    public NVRDVR(){

    }
    public  NVRDVR(String assetId,int channelCapacity,String hddCapacity,int hddCount,int netWorkPort,String brand,Item item){
        this.assetId=assetId;
        this.channelCapacity=channelCapacity;
        this.hddCapacity=hddCapacity;
        this.hddCount=hddCount;
        this.netWorkPort=netWorkPort;
        this.brand=brand;
        this.item=item;

    }

    // Getter Methods
    public int getId() {
        return id;
    }

    public String getAssetId() {
        return assetId;
    }

    public int getChannelCapacity() {
        return channelCapacity;
    }

    public String getHddCapacity() {
        return hddCapacity;
    }

    public int getHddCount() {
        return hddCount;
    }

    public int getNetWorkPort() {
        return netWorkPort;
    }

    public String getBrand() {
        return brand;
    }
    public Item getItem(){
        return item;
    }
    // Setter Methods
    public void setId(int id) {
        this.id = id;
    }

    public void setAssetId(String assetId) {
        this.assetId = assetId;
    }

    public void setChannelCapacity(int channelCapacity) {
        this.channelCapacity = channelCapacity;
    }

    public void setHddCapacity(String hddCapacity) {
        this.hddCapacity = hddCapacity;
    }

    public void setHddCount(int hddCount) {
        this.hddCount = hddCount;
    }

    public void setNetWorkPort(int netWorkPort) {
        this.netWorkPort = netWorkPort;
    }

    public void setItem(Item item){
        this.item=item;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }
}
