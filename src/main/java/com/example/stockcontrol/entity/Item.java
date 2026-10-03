package com.example.stockcontrol.entity;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;


@Entity
public class Item {
   @Id
   @GeneratedValue(strategy=GenerationType.IDENTITY)
   private long id;
   private String itemId;
   private String name;
   private String sn;
   private int quantity;
   private String status;

    public Item(){
      
    };

    public Item(String itemId,String name, String sn, int quantity,String status) {
        this.itemId=itemId;
        this.name = name;
        this.sn = sn;
        this.quantity = quantity;
        this.status=status;
    }
    public void setId(Long id){
        this.id=id;
    }
    public Long getId(){
        return id;
    }
    public void setItemId(String itemId){
        this.itemId=itemId;
    }
    public String getItemId(){
        return itemId;
    }
    public void setName(String name){
        this.name=name;
    }
    public String getName(){
        return name;
    }
    public void setSN(String sn){
        this.sn=sn;
    }
    public void setQuantity(int quantity){
        this.quantity=quantity;
    }
    public String getSn(){
        return sn;
    }
    public Integer getQuantity(){
        return quantity;
    }
    public String getStatus(){
        return status;
    }
    public void setStatus(String status){
        this.status=status;
    }
}
 
