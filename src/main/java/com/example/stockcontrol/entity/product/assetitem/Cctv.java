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

@Getter 
@Setter 
@Entity 
public class Cctv extends ProductEntity{
    @Id 
    @GeneratedValue (strategy=GenerationType.IDENTITY)
     private int id;
     private String assetId;
     private String resolution;
     private String type;
     private String indoorOutdoor;
     private String conectivity;
     private String macAddress;
    @OneToOne 
    @JoinColumn(name = "item_id")
    private Item item;
    public Cctv(){

    }

    public Cctv(String assetId,String resolution,String type,String indoorOutdoor,String conectivity,String macAddress,Item item){
        this.assetId=assetId;
        this.resolution=resolution;
        this.type=type;
        this.indoorOutdoor=indoorOutdoor;
        this.conectivity=conectivity;
        this.macAddress=macAddress;
        this.item=item;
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

        public String getResolution() {
            return resolution;
        }

        public void setResolution(String resolution) {
            this.resolution = resolution;
        }

        public String getType() {
            return type;
        }

        public void setType(String type) {
            this.type = type;
        }

        public String getIndoorOutdoor() {
            return indoorOutdoor;
        }

        public void setIndoorOutdoor(String indoorOutdoor) {
            this.indoorOutdoor = indoorOutdoor;
        }

        public String getConectivity() {
            return conectivity;
        }

        public void setConectivity(String conectivity) {
            this.conectivity = conectivity;
        }

        public String getMacAddress() {
            return macAddress;
        }

        public void setMacAddress(String macAddress) {
            this.macAddress = macAddress;
        }

        public Item getItem() {
            return item;
        }

        public void setItem(Item item) {
            this.item = item;
        }
}
