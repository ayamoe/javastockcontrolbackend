package com.example.stockcontrol.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import lombok.Getter;
import lombok.Setter;
@Setter 
@Getter 
@Entity
public class Computer {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    private int ram;
    private String cpu;
    private String ssd;
    private int graphic;
    private String type;

    @OneToOne
    @JoinColumn(name = "item_id")
    private Item item;

    public Computer() {
    }
    public Computer(int ram, String cpu, String ssd,
                    int graphic, String type, Item item) {
        this.ram = ram;
        this.cpu = cpu;
        this.ssd = ssd;
        this.graphic = graphic;
        this.type = type;
        this.item = item;
        
    }
    
}