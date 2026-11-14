package com.example.stockcontrol.service.products.handler;


import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.example.stockcontrol.entity.product.Item;
import com.example.stockcontrol.entity.product.assetitem.Computer;
import com.example.stockcontrol.entity.product.assetitem.ProductEntity;
import com.example.stockcontrol.dto.responsedto.products.ResponseComputer;
import com.example.stockcontrol.dto.responsedto.products.ResponseItem;
import com.example.stockcontrol.dto.resquestdto.products.ProductRequest;
import com.example.stockcontrol.dto.resquestdto.products.RequestComputer;
import com.example.stockcontrol.repository.products.ComputerRepository;

@Service
public class ComputerHandler implements ProductHandler<RequestComputer,Computer,ResponseComputer> {
  private final ComputerRepository computerRepository;
  private final ItemResponseMapper itemResponseMapper;
  public ComputerHandler(ComputerRepository computerRepository,ItemResponseMapper itemResponseMapper){
    this.computerRepository=computerRepository;
    this.itemResponseMapper=itemResponseMapper;
  }
    @Override 
    public String getType(){
        return "COMPUTER";
    }
     @Override  
    public ResponseComputer toResponse(Computer computer) {

        Item item=computer.getItem();
        ResponseItem responseItem =  itemResponseMapper.toResponse(item);

        return new ResponseComputer(
            responseItem,
            computer.getAssetId(),
            computer.getHostName(),
            computer.getRam(),
            computer.getCpu(),
            computer.getSsd(),
            computer.getGraphic(),
            computer.getType(),
            computer.getMacAddress(),
            computer.getScreenSize()
        );
    } 

    @Override
    public ResponseComputer saveProduct(Item item,ProductRequest productRequest) {
       RequestComputer request = (RequestComputer) productRequest;
       Computer com=new Computer();
       com.setAssetId(request.assetId());
       com.setHostName(request.hostName());
       com.setRam(request.ram());
       com.setSsd(request.ssd());
       com.setCpu(request.cpu());
       com.setGraphic(request.graphic());
       com.setType(request.type());
       com.setMacAddress(request.macAddress());
       com.setScreenSize(request.screenSize());
       com.setItem(item);
    
      return  toResponse(computerRepository.save(com));
       
    }

   
    @Override
    public Page<Object> readProduct(Pageable pageable) {
     return  computerRepository.findAll(pageable).map(computer -> toResponse(computer));
    }
    @Override
    public ResponseComputer updateProduct(Item item, ProductRequest productRequest,ProductEntity entity) {
        RequestComputer request=(RequestComputer) productRequest;
        Computer computer=(Computer) entity;
        computer.setItem(item);
        computer.setSsd(request.ssd());
        computer.setCpu(request.cpu());
        computer.setType(request.type());
        computer.setAssetId(request.assetId());
        computer.setGraphic(request.graphic());
        computer.setMacAddress(request.macAddress());
        computer.setScreenSize(request.screenSize());

        return toResponse(computerRepository.save(computer));
    }
    @Override 
    public Object findById(Integer id){
       return computerRepository.findById(id).orElseThrow(() -> new RuntimeException("Computer is not found"));
       
    }

    @Override
    public void deleteProduct(Integer id) {
        // Computer delete logic
    }
}
