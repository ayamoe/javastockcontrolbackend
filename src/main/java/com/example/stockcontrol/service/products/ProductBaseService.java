package com.example.stockcontrol.service.products;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.stockcontrol.entity.product.Item;
import com.example.stockcontrol.repository.products.ItemRepository;
import com.example.stockcontrol.service.BaseService;

public abstract class ProductBaseService extends BaseService<Item, Long> {
    protected final ItemRepository itemRepository;
    protected final ProductHandlerRegistry productHandlerRegistry;

    public ProductBaseService(
        ItemRepository itemRepository,
        ProductHandlerRegistry productHandlerRegistry
    ) {
        this.itemRepository = itemRepository;
        this.productHandlerRegistry = productHandlerRegistry;
    }

    @Override
    public JpaRepository<Item, Long> repository() {
        return itemRepository;
    }
}
