package com.example.stockcontrol.entity;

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
public class Users {
   @Id 
   @GeneratedValue (strategy=GenerationType.IDENTITY)
   private int id;
   private String name;
   private String username;
   private String password;
   @ManyToOne 
   @JoinColumn (name ="role_id")
   private Role role;
   public Users(){

   };
   public Users(String name,String username,String password,Role role){
     this.name=name;
     this.role=role;
     this.username=username;
     this.password=password;
   };
   public String getUsername() {
    return username;
 }
 public String getPassword(){
  return password;
 }
 public Role getRole(){
  return role;
 }
 public void setName(String name){
  this.name=name;
 }
 public void setUsername(String username){
  this.username=username;
 }
 public void setPassword(String password){
  this.password=password;
 }
 public void setRole(Role role){
   this.role=role;
 }
}
