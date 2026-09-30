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
@NoArgsConstructor 
@Getter 
@Setter 
@Entity 
public class Ups {
       @Id 
       @GeneratedValue (strategy=GenerationType.IDENTITY)
       private int id;
       private int watt;
       @OneToOne 
       @JoinColumn (name = "item_id")
       private Item item;
       
       public Ups(Integer watt,Item item){
        this.watt=watt;
        this.item=item;
       }
}
