package com.example.stockcontrol.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
@Getter 
@Setter 
@Entity
@NoArgsConstructor 
public class Department {
  @Id 
  @GeneratedValue (strategy=GenerationType.IDENTITY)
  private int id;
  private String name;
  private String location;
  public Department(String name,String location){
    this.name=name;
    this.location=location;
  }
}
