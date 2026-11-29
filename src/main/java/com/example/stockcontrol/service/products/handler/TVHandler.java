package com.example.stockcontrol.service.products.handler;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Component;

import com.example.stockcontrol.dto.responsedto.products.ResponseItem;
import com.example.stockcontrol.dto.responsedto.products.ResponseTV;
import com.example.stockcontrol.dto.responsedto.products.ResponseUps;
import com.example.stockcontrol.dto.resquestdto.products.ProductRequest;
import com.example.stockcontrol.dto.resquestdto.products.RequestTV;
import com.example.stockcontrol.entity.product.Item;
import com.example.stockcontrol.entity.product.assetitem.ProductEntity;
import com.example.stockcontrol.entity.product.assetitem.TV;
import com.example.stockcontrol.repository.products.TVRepository;
@Component 
public class TVHandler implements ProductHandler<RequestTV,TV,ResponseTV> {
      private final TVRepository tvRepository;
      private final ItemResponseMapper itemResponseMapper;
      public TVHandler(TVRepository tvRepository,ItemResponseMapper itemResponseMapper){
        this.tvRepository=tvRepository;
        this.itemResponseMapper=itemResponseMapper;
      }
      @Override 
      public String getType(){
        return "TV";
      }
      @Override 
      public ResponseTV toResponse(TV tv){
        Item item=tv.getItem();
        ResponseItem responseItem= itemResponseMapper.toResponse(item);
        return new ResponseTV(
           responseItem,
           tv.getAssetId(),
           tv.getScreenSize(),
           tv.getResolution(),
           tv.getHdmiPorts(),
           tv.getUsbPorts(),
           tv.getWifiSupported(),
           tv.getPowerConsumption()
        );


      }
      @Override 
      public ResponseTV saveProduct(Item item,ProductRequest productRequest){
        RequestTV request= (RequestTV) productRequest;
        TV tv=new TV();
        tv.setItem(item);
        tv.setPowerConsumption(request.powerConsumption());
        tv.setAssetId(request.assetId());
        tv.setHdmiPorts(request.hdmiPorts());
        tv.setPowerConsumption(request.powerConsumption());
        tv.setResolution(request.resolution());
        tv.setUsbPorts(request.usbPorts());
        tv.setWifiSupported(request.wifiSupported());

        return toResponse(tvRepository.save(tv));

      }
        @Override
    public Page<Object> readProduct(Pageable pageable) {
        
        return tvRepository.findAll(pageable).map(tv-> toResponse(tv));
    }

    @Override
    public ResponseTV updateProduct(
            Item item,
            ProductRequest productRequest,
            ProductEntity entity) {
        
        return null;
    }

    @Override
    public Object findById(Integer id) {
      
        return null;
    }

    @Override
    public void deleteProduct(Integer id) {
        // TODO
    }
}
