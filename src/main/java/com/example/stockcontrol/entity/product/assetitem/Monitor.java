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
public class Monitor extends ProductEntity {
   @Id 
   @GeneratedValue (strategy=GenerationType.IDENTITY)
   private int id;
   private String assetId;
   private String screenSize;
   private String resolution;   
   private String ports;
   
    @OneToOne
    @JoinColumn(name = "item_id")
    private Item item;
    public Monitor(){

    }
   public Monitor(String assetId,String screenSize,String resolution,String ports,Item item){
      this.assetId=assetId;
      this.screenSize=screenSize;
      this.resolution=resolution;
      this.ports=ports;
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

   public String getScreenSize() {
      return screenSize;
   }

   public void setScreenSize(String screenSize) {
      this.screenSize = screenSize;
   }

   public String getResolution() {
      return resolution;
   }

   public void setResolution(String resolution) {
      this.resolution = resolution;
   }

   public String getPorts() {
      return ports;
   }

   public void setPorts(String ports) {
      this.ports = ports;
   }

   public Item getItem() {
      return item;
   }

   public void setItem(Item item) {
      this.item = item;
   }
   }
