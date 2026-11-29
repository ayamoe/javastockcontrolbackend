package com.example.stockcontrol.service.products.handler;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Component;

import com.example.stockcontrol.dto.responsedto.products.ResponseAccessories;

import com.example.stockcontrol.dto.responsedto.products.ResponseItem;
import com.example.stockcontrol.dto.resquestdto.products.ProductRequest;
import com.example.stockcontrol.dto.resquestdto.products.RequestAccessories;
import com.example.stockcontrol.entity.product.AccessoriesField;
import com.example.stockcontrol.entity.product.Item;
import com.example.stockcontrol.entity.product.assetitem.ProductEntity;
import com.example.stockcontrol.repository.products.AccessoriesRepository;
@Component 
public class AccessoriesHandler implements  ProductHandler<RequestAccessories, AccessoriesField, ResponseAccessories>{
    private final AccessoriesRepository accessoriesRepository;
    private final ItemResponseMapper itemResponseMapper;
    public AccessoriesHandler(AccessoriesRepository accessoriesRepository,ItemResponseMapper itemResponseMapper){
        this.accessoriesRepository=accessoriesRepository;
        this.itemResponseMapper=itemResponseMapper;
    }
    @Override 
    public String getType(){
        return "ACCESSORY";
    }
    @Override
    public ResponseAccessories toResponse(AccessoriesField accessories) {

        Item item=accessories.getItem();
        ResponseItem responseItem =  itemResponseMapper.toResponse(item);

        return new ResponseAccessories(
            responseItem,
            accessories.getAccessoryType(),
            accessories.getConnectionType(),
            accessories.getWiredType(),
            accessories.getCompatibleDevice()
            );
    } 

    @Override
    public ResponseAccessories saveProduct(Item item,ProductRequest productRequest) {
       RequestAccessories request = (RequestAccessories) productRequest;
       AccessoriesField accessories=new AccessoriesField();
       accessories.setItem(item);
       accessories.setAccessoryType(request.accessoryType());
       accessories.setConnectionType(request.connectionType());
       accessories.setWiredType(request.WiredWireless());
       accessories.setCompatibleDevice(request.compatibaleDevice());

      return  toResponse(accessoriesRepository.save(accessories));
       
    }

   
    @Override
    public Page<Object> readProduct(Pageable pageable) {
     return  accessoriesRepository.findAll(pageable).map(AccessoriesField -> toResponse(AccessoriesField));
    }
    @Override
    public ResponseAccessories updateProduct(Item item, ProductRequest productRequest,ProductEntity entity) {
        RequestAccessories request= (RequestAccessories) productRequest;
        AccessoriesField accessories=(AccessoriesField) entity;
        accessories.setAccessoryType(request.accessoryType());
        accessories.setCompatibleDevice(request.compatibaleDevice());
    
    

        return toResponse(accessoriesRepository.save(accessories));
    }
    @Override 
    public Object findById(Integer id){
       return accessoriesRepository.findById(id).orElseThrow(() -> new RuntimeException("Computer is not found"));
       
    }

    @Override
    public void deleteProduct(Integer id) {
        // Computer delete logic
    }

}
