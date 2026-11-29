package com.example.stockcontrol.service.products;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.stockcontrol.entity.product.Item;
import com.example.stockcontrol.dto.resquestdto.products.ProductRequest;
import com.example.stockcontrol.repository.products.ItemRepository;
import com.example.stockcontrol.service.products.handler.ProductHandler;
@Service
public class ProductCreateService extends ProductBaseService {

    public ProductCreateService(ItemRepository itemRepository ,ProductHandlerRegistry productHandlerRegistry){
            super(itemRepository,productHandlerRegistry);
    }
  
   @Transactional 
    public Object saveProduct(ProductRequest request,String type){
       Item i= createItemObject(request.item()); 
       Item item = save(i); // Save Item In Database 
       System.out.println("Type"+type);
       ProductHandler<?,?,?> handler = productHandlerRegistry.getHandler(type); // Get Handler Type OF Controller
       return handler.saveProduct(item,request); // Save Product IN Relatated Handler

    }
  
}
