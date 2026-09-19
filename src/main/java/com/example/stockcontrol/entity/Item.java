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
   private String name;
   private String sn;
   private int quantity;

    public Item(){
      
    };

    public Item(String name, String sn, int quantity) {
        this.name = name;
        this.sn = sn;
        this.quantity = quantity;
    }
}
