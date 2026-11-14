package com.example.stockcontrol.entity.product.assetitem;

import com.example.stockcontrol.entity.product.Item;

public abstract  class ProductEntity {
    public abstract int getId();

    public abstract Item getItem();

    public abstract void setItem(Item item);
}
