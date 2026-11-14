
package com.example.stockcontrol.entity.product;

import java.time.LocalDate;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;


import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
public class Item {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long Id;
    private String name;
    private String model;
    private String sn;
    private String status;
    private String warrantyExpiry;
    private String remarks;
    @Column(name = "item_condition")
    private String condition;

    @Column(name = "created_date")
    private LocalDate date;


    // Default Constructor
    public Item() {

    }


    // Parameterized Constructor
    public Item(
            String name,
            String sn,
            String model,
            String condition,
            String status,
            String warrantyExpiry,
            String remarks,
            LocalDate date
    ) {
        this.name = name;
        this.sn = sn;
        this.model = model;
        this.condition = condition;
        this.status = status;
        this.warrantyExpiry = warrantyExpiry;
        this.remarks = remarks;
        this.date = date;
    }
    public long getItemId() {
    return Id;
}

public void setId(long id) {
    this.Id = Id;
}

public String getName() {
    return name;
}

public void setName(String name) {
    this.name = name;
}

public String getSn() {
    return sn;
}

public void setSn(String sn) {
    this.sn = sn;
}

public String getModel() {
    return model;
}

public void setModel(String model) {
    this.model = model;
}

public String getCondition() {
    return condition;
}

public void setCondition(String condition) {
    this.condition = condition;
}

public String getStatus() {
    return status;
}

public void setStatus(String status) {
    this.status = status;
}

public String getWarrantyExpiry() {
    return warrantyExpiry;
}

public void setWarrantyExpiry(String warrantyExpiry) {
    this.warrantyExpiry = warrantyExpiry;
}

public String getRemarks() {
    return remarks;
}

public void setRemarks(String remarks) {
    this.remarks = remarks;
}

public LocalDate getDate() {
    return date;
}

public void setDate(LocalDate date) {
    this.date = date;
}



}
