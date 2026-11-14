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
@Entity 
@Getter 
@Setter 
 

public class MobileDevice extends ProductEntity{
    @Id 
    @GeneratedValue (strategy=GenerationType.IDENTITY)
    private int id;
    private String assetId;
    private String deviceType;
    private String operatingSystem;
    private String ram;
    private String storageCapacity;
    private String imei;
     @OneToOne
    @JoinColumn(name = "item_id")
    private Item item;
     public MobileDevice(){
       
     }
     public MobileDevice(String assetId,String deviceType,String operatingSystem,String ram,String storageCapacity,String imei,Item item){
            this.assetId=assetId;
            this.deviceType=deviceType;
            this.operatingSystem=operatingSystem;
            this.ram=ram;
            this.storageCapacity=storageCapacity;
            this.imei=imei;
            this.item=item;
     }
       public int getId(){
              return id;
       }
       public String getAssetId() {
       return assetId;
       }

       public void setAssetId(String assetId) {
       this.assetId = assetId;
       }

       public String getDeviceType() {
       return deviceType;
       }

       public void setDeviceType(String deviceType) {
       this.deviceType = deviceType;
       }

       public String getOperatingSystem() {
       return operatingSystem;
       }

       public void setOperatingSystem(String operatingSystem) {
       this.operatingSystem = operatingSystem;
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

       public String getImei() {
       return imei;
       }

       public void setImei(String imei) {
       this.imei = imei;
       }

       public Item getItem() {
       return item;
       }

       public void setItem(Item item) {
       this.item = item;
       }
}
