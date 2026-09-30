package com.example.stockcontrol.entity;

import java.util.HashSet;
import java.util.Set;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import lombok.NoArgsConstructor;

@Entity 
@NoArgsConstructor 
public class Role {
    @Id 
    @GeneratedValue (strategy=GenerationType.IDENTITY)
    private int id;
    private String name;

    @ManyToMany 
    @JoinTable(
        name = "role_permissions",
        joinColumns = @JoinColumn (name = "role_id"),
        inverseJoinColumns = @JoinColumn (name = "permission_id")
    )
    private final Set<Permission> permissions = new HashSet<>();

    public Set<Permission> getPermissions() {
        return permissions;
    }
  
    public Role(String name){
        this.name=name;
    }
    public String getName(){
        return name;
    }
}
