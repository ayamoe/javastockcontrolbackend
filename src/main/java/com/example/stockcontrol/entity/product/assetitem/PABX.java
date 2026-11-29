
package com.example.stockcontrol.entity.product.assetitem;

import com.example.stockcontrol.entity.product.Item;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;

@Entity
public class PABX extends ProductEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    private String assetId;
    private String extNumber;

    @OneToOne
    @JoinColumn(name = "item_id")
    private Item item;

    public PABX() {
    }

    public PABX(String assetId, String extNumber,Item item) {
        this.assetId = assetId;
        this.extNumber = extNumber;
        this.item=item;
    }

    // Getter Methods
    public int getId() {
        return id;
    }

    public String getAssetId() {
        return assetId;
    }

    public String getExtNumber() {
        return extNumber;
    }

    public Item getItem() {
        return item;
    }

    // Setter Methods
    public void setId(int id) {
        this.id = id;
    }

    public void setAssetId(String assetId) {
        this.assetId = assetId;
    }

    public void setExtNumber(String extNumber) {
        this.extNumber = extNumber;
    }

    public void setItem(Item item) {
        this.item = item;
    }
}
