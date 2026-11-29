package com.example.stockcontrol.entity;

import java.time.LocalDateTime;

import com.example.stockcontrol.entity.product.Item;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
@Getter 
@Setter 
@NoArgsConstructor 
@Entity 
@Table(name = "activitylog")

public class ActivityLog {
  @Id 
  @GeneratedValue  (strategy=GenerationType.IDENTITY)
  private int id;
  private String action;
  private String remarks;
  
  @Column(name = "actiondate")
  private LocalDateTime dateTime;

  @ManyToOne 
  @JoinColumn (name ="User_Id")
  private Users user;

  @ManyToOne
  @JoinColumn (name ="Item_Id")
  private Item item;

  public ActivityLog(String action ,LocalDateTime dateTime,String remarks,Item item,Users user){
    this.remarks=remarks;
    this.action=action;
    this.dateTime=dateTime;
    this.item=item;
    this.user=user;
  }

}
