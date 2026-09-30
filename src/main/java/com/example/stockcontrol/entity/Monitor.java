package com.example.stockcontrol.entity;


import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
@Getter 
@Setter 
@NoArgsConstructor 
@Entity 
public class Monitor {
   @Id 
   @GeneratedValue (strategy=GenerationType.IDENTITY)
   private int id;
   private String resolution;
   
    @OneToOne
    @JoinColumn(name = "item_id")
    private Item item;
   public Monitor(String resolution,Item item){
      this.resolution=resolution;
      this.item=item;
   }
}
