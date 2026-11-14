package com.example.stockcontrol.service.products;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.example.stockcontrol.repository.products.ItemRepository;
import com.example.stockcontrol.service.products.handler.ProductHandler;

@Service 
public class ProductReadService extends ProductBaseService {
    
    public ProductReadService(ItemRepository itemRepository,ProductHandlerRegistry productHandlerRegistry){
        super(itemRepository, productHandlerRegistry);
    }
    
    public Page<Object> readProduct(Pageable pageable,String type){
        ProductHandler<?,?,?> handler=productHandlerRegistry.getHandler(type);       
        return handler.readProduct(pageable);
     
    }
    
}
