package com.example.stockcontrol.service.products.handler;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Component;
import com.example.stockcontrol.dto.responsedto.products.ResponseComputerParts;
import com.example.stockcontrol.dto.responsedto.products.ResponseItem;
import com.example.stockcontrol.dto.resquestdto.products.ProductRequest;

import com.example.stockcontrol.dto.resquestdto.products.RequestComputerParts;
import com.example.stockcontrol.entity.product.ComputerParts;
import com.example.stockcontrol.entity.product.Item;

import com.example.stockcontrol.entity.product.assetitem.ProductEntity;
import com.example.stockcontrol.repository.products.ComputerPartRepository;

@Component 
public class ComputerPartHandler implements ProductHandler<RequestComputerParts,ComputerParts,ResponseComputerParts> {
    private final ComputerPartRepository computerPartRepository;
  private final ItemResponseMapper itemResponseMapper;
  public ComputerPartHandler(ComputerPartRepository computerPartRepository,ItemResponseMapper itemResponseMapper){
    this.computerPartRepository=computerPartRepository;
    this.itemResponseMapper=itemResponseMapper;
  }
    @Override 
    public String getType(){
        return "COMPUTERPARTS";
    }
     @Override  
    public ResponseComputerParts toResponse(ComputerParts computerparts) {

        Item item=computerparts.getItem();
        ResponseItem responseItem =  itemResponseMapper.toResponse(item);

        return new ResponseComputerParts(
            responseItem,
            computerparts.getPartType(),
            computerparts.getCapacity(),
            computerparts.getInstallationStatus()
        );
    } 

    @Override
    public ResponseComputerParts saveProduct(Item item,ProductRequest productRequest) {
       RequestComputerParts request = (RequestComputerParts) productRequest;
       ComputerParts compart=new ComputerParts();
       compart.setCapacity(request.capacity());
       compart.setInstallationStatus(request.installedStatus());
       compart.setPartType(request.partType());
      
       compart.setItem(item);
    
      return  toResponse(computerPartRepository.save(compart));
       
    }

   
    @Override
    public Page<Object> readProduct(Pageable pageable) {
     return  computerPartRepository.findAll(pageable).map(computerparts-> toResponse(computerparts));
    }
    @Override
    public ResponseComputerParts updateProduct(Item item, ProductRequest productRequest,ProductEntity entity) {
        RequestComputerParts request=(RequestComputerParts) productRequest;
        ComputerParts computerpart=(ComputerParts) entity;
        

        return toResponse(computerPartRepository.save(computerpart));
    }
    @Override 
    public Object findById(Integer id){
       return computerPartRepository.findById(id).orElseThrow(() -> new RuntimeException("Computer is not found"));
       
    }

    @Override
    public void deleteProduct(Integer id) {
        // Computer delete logic
    }

}
