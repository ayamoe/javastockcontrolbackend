package com.example.stockcontrol.entity.product.assetitem;

import com.example.stockcontrol.entity.product.Item;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;

@Entity
public class Printer extends ProductEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    private String assetId;
    private String printTechnology;
    private String printerType;
    private String colorType;
    private String connectivity;
    private String inkModel;
    private int pageCount;

    @OneToOne
    @JoinColumn(name = "item_id")
    private Item item;

    public Printer() {
    }

    public Printer(String assetId, String printTechnology,
            String printerType, String colorType,
            String connectivity, String inkModel,
            Integer pageCount, Item item) {

        this.assetId = assetId;
        this.printTechnology = printTechnology;
        this.printerType = printerType;
        this.colorType = colorType;
        this.connectivity = connectivity;
        this.inkModel = inkModel;
        this.pageCount = pageCount;
        this.item = item;
    }

    // Getter Methods

    public int getId() {
        return id;
    }

    public String getAssetId() {
        return assetId;
    }

    public String getPrintTechnology() {
        return printTechnology;
    }

    public String getPrinterType() {
        return printerType;
    }

    public String getColorType() {
        return colorType;
    }

    public String getConnectivity() {
        return connectivity;
    }

    public String getInkModel() {
        return inkModel;
    }

    public int getPageCount() {
        return pageCount;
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

    public void setPrintTechnology(String printTechnology) {
        this.printTechnology = printTechnology;
    }

    public void setPrinterType(String printerType) {
        this.printerType = printerType;
    }

    public void setColorType(String colorType) {
        this.colorType = colorType;
    }

    public void setConnectivity(String connectivity) {
        this.connectivity = connectivity;
    }

    public void setInkModel(String inkModel) {
        this.inkModel = inkModel;
    }

    public void setPageCount(int pageCount) {
        this.pageCount = pageCount;
    }

    public void setItem(Item item) {
        this.item = item;
    }
}