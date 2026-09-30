package com.example.stockcontrol.entity;

import java.time.LocalDateTime;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import lombok.Getter;
import lombok.Setter;

@Getter 
@Setter 
@Entity 
public class Assignment {
   @Id 
   @GeneratedValue (strategy=GenerationType.IDENTITY)
   private int id;
   private int quanity;
   private LocalDateTime dateTime;
   private String remarks;
   @ManyToOne 
   @JoinColumn (name="User_Id")
   private Users users;

   @ManyToOne 
   @JoinColumn (name="Item_Id")
   private Item item;

   @ManyToOne 
   @JoinColumn (name="From_Dept_Id")
   private Department fromdepartment;

   @ManyToOne
   @JoinColumn(name = "To_Dept_Id")
   private Department toDepartment;

   public Assignment(){

   }
   public Assignment(int quanity,LocalDateTime dateTime,String remarks){
    this.quanity=quanity;
    this.dateTime=dateTime;
    this.remarks=remarks;
   }
}
