package com.example.stockcontrol.service.products;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.stockcontrol.entity.product.Cable;
import com.example.stockcontrol.entity.product.ITtools;
import com.example.stockcontrol.entity.product.Item;
import com.example.stockcontrol.dto.resquestdto.products.ProductRequest;
import com.example.stockcontrol.dto.resquestdto.products.RequestCable;
import com.example.stockcontrol.dto.resquestdto.products.RequestITTOOLS;
import com.example.stockcontrol.repository.products.CableRepository;
import com.example.stockcontrol.repository.products.ITToolsRepository;
import com.example.stockcontrol.repository.products.ItemRepository;
import com.example.stockcontrol.service.products.handler.ProductHandler;
@Service
public class ProductCreateService extends ProductBaseService {
    private  final ITToolsRepository itToolsRepository;
    private  final CableRepository cableRepository;

    public ProductCreateService(ITToolsRepository itToolsRepository,CableRepository cableRepository,ItemRepository itemRepository ,ProductHandlerRegistry productHandlerRegistry){
        super(itemRepository,productHandlerRegistry);
        this.itToolsRepository=itToolsRepository;
        this.cableRepository=cableRepository;
    }
  
   @Transactional 
    public Object saveProduct(ProductRequest request,String type){
       Item i= createItemObject(request.item()); 
       Item item = save(i); // Save Item In Database 
       System.out.println("Type"+type);
       ProductHandler<?,?,?> handler = productHandlerRegistry.getHandler(type); // Get Handler Type OF Controller
       return handler.saveProduct(item,request); // Save Product IN Relatated Handler

    }
  
    public Object saveITTOOLS(RequestITTOOLS request){
         ITtools tool=new ITtools(request.name(),request.toolType(),request.model(),request.condition(),request.Quanity());
         return itToolsRepository.save(tool);
    }
    public Object saveCable(RequestCable request){
        Cable cable = new Cable(request.cableType(),request.cableCategory(),request.length(),request.lengthUnit(),request.connectorType(),request.shielded(),request.color(),request.quantity());
        return cableRepository.save(cable);
    }
  
}
