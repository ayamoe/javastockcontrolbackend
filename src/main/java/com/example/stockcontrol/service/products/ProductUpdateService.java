package com.example.stockcontrol.service.products;

import org.springframework.stereotype.Service;

import com.example.stockcontrol.entity.product.Item;
import com.example.stockcontrol.entity.product.assetitem.Computer;
import com.example.stockcontrol.dto.resquestdto.products.ProductRequest;
import com.example.stockcontrol.repository.products.ItemRepository;
import com.example.stockcontrol.service.products.handler.ProductHandler;

import jakarta.transaction.Transactional;


@Service
public class ProductUpdateService extends ProductBaseService {
        public ProductUpdateService(ItemRepository itemRepository,ProductHandlerRegistry productHandlerRegistry){
            super(itemRepository, productHandlerRegistry);
        }
        @Transactional 
        public void updateProduct(ProductRequest request,int id,String type){
            ProductHandler<?,?,?> handler=productHandlerRegistry.getHandler(type);
            
            Computer computer=(Computer) handler.findById(id);
            
            Item item=computer.getItem();            
            updateItem(item, request.item());

            handler.updateProduct(item,request,computer);
            
        }
}
