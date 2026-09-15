package com.example.stockcontrol.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity 
public class Users {
   @Id 
   @GeneratedValue (strategy=GenerationType.IDENTITY)
   private Long id;
   private String name;
   private String role;
   private String username;
   private String password;
   public Users(){

   };
   public Users(String name,String role,String username,String password){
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
 public String getRole(){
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
 public void setRole(String role){
   this.role=role;
 }
}
