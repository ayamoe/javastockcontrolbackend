package com.example.stockcontrol.service.products.handler;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

import com.example.stockcontrol.dto.responsedto.products.ResponseCCTV;
import com.example.stockcontrol.entity.product.Item;
import com.example.stockcontrol.entity.product.assetitem.Computer;
import com.example.stockcontrol.entity.product.assetitem.ProductEntity;
import com.example.stockcontrol.dto.responsedto.products.ResponseComputer;
import com.example.stockcontrol.dto.responsedto.products.ResponseItem;
import com.example.stockcontrol.dto.resquestdto.products.ProductRequest;
import com.example.stockcontrol.dto.resquestdto.products.RequestCCTV;

import com.example.stockcontrol.entity.product.assetitem.Cctv;
import com.example.stockcontrol.repository.products.CctvRepository;


@Component 
public class CCTVHandler implements ProductHandler<RequestCCTV, Cctv, ResponseCCTV> {

    private final CctvRepository cctvRepository;
    private final ItemResponseMapper itemResponseMapper;

    public CCTVHandler(
            CctvRepository cctvRepository,
            ItemResponseMapper itemResponseMapper) {
        this.cctvRepository= cctvRepository;
        this.itemResponseMapper = itemResponseMapper;
    }

    @Override
    public String getType() {
        return "CCTV";
    }

    @Override
    public ResponseCCTV toResponse(Cctv cctv) {
          Item item=cctv.getItem();
        ResponseItem responseItem =  itemResponseMapper.toResponse(item);

        return new ResponseCCTV(
            responseItem,
            cctv.getAssetId(),
            cctv.getResolution(),
            cctv.getType(),
            cctv.getIndoorOutdoor(),
            cctv.getConectivity(),
            cctv.getMacAddress()
            
        );
        
    }

    @Override
    public ResponseCCTV saveProduct(Item item, ProductRequest productRequest) {
         RequestCCTV request= (RequestCCTV) productRequest;
         Cctv cctv=new Cctv();
         cctv.setItem(item);
         cctv.setAssetId(request.assetId());
         cctv.setConectivity(request.connectivity());
         cctv.setIndoorOutdoor(request.indoorOutdoor());
         cctv.setMacAddress(request.macAddress());
         cctv.setResolution(request.resolution());
         cctv.setType(request.type());
        return toResponse(cctvRepository.save(cctv));
    }

    @Override
    public Page<Object> readProduct(Pageable pageable) {
        
        return cctvRepository.findAll(pageable).map(cctv -> toResponse(cctv));
    }

    @Override
    public ResponseCCTV updateProduct(
            Item item,
            ProductRequest productRequest,
            ProductEntity entity) {
        
        return null;
    }

    @Override
    public Object findById(Integer id) {
        
        return cctvRepository.findById(id).orElseThrow(()-> new RuntimeException("CCTV is not found"));
    }

    @Override
    public void deleteProduct(Integer id) {
        // TODO
    }
}