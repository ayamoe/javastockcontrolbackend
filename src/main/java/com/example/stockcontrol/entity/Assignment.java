package com.example.stockcontrol.entity;

import java.time.LocalDate;

import com.example.stockcontrol.entity.product.Item;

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
   private int assignId;
   private int quantity;
   private LocalDate date;
   private String transferUser;
   private String receiveUser;
   private String type;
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
   public Assignment(
      int quantity,
      int assignId,
      LocalDate date,
      String transferUser,
      String receiveUser,
      String type,
      String remarks,
      Department dept,
      Item item){
    this.quantity=quantity;
    this.assignId=assignId;
    this.date=date;
    this.transferUser=transferUser;
    this.receiveUser=receiveUser;
    this.type=type;
    this.remarks=remarks;
    this.toDepartment=dept;
    this.item=item;
    
   }
}
