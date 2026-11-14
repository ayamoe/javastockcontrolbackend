package com.example.stockcontrol.service.products.handler;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.example.stockcontrol.entity.product.assetitem.ProductEntity;
import com.example.stockcontrol.dto.responsedto.products.ResponseItem;
import com.example.stockcontrol.dto.responsedto.products.ResponseUps;
import com.example.stockcontrol.dto.resquestdto.products.ProductRequest;
import com.example.stockcontrol.dto.resquestdto.products.RequestUps;
import com.example.stockcontrol.entity.product.Item;

import com.example.stockcontrol.entity.product.assetitem.Ups;

import com.example.stockcontrol.repository.products.UpsRepository;


@Service
public class UPSHandler implements ProductHandler<RequestUps, Ups, ResponseUps> {

    private final UpsRepository upsRepository;
    private final ItemResponseMapper itemResponseMapper;

    public UPSHandler(
            UpsRepository upsRepository,
            ItemResponseMapper itemResponseMapper) {
        this.upsRepository=upsRepository;
        this.itemResponseMapper = itemResponseMapper;
    }

    @Override
    public String getType() {
        // TODO
        return "UPS";
    }

    @Override
    public ResponseUps toResponse(Ups ups) {
          Item item=ups.getItem();
        ResponseItem responseItem =  itemResponseMapper.toResponse(item);

        return new ResponseUps(
            responseItem,
            ups.getAssetId(),
            ups.getCapacityVA(),
            ups.getCapacityWatt(),
            ups.getBatteryCount(),
            ups.getBatteryCapacity(),
            ups.getBackupTime()         
        );
        
    }

    @Override
    public ResponseUps saveProduct(Item item, ProductRequest productRequest) {
       
        RequestUps request=(RequestUps) productRequest;
        Ups ups=new Ups();
        ups.setItem(item);
        ups.setAssetId(request.assetId());
        ups.setCapacityVA(request.capacityVA());
        ups.setCapacityWatt(request.capacityWatt());
        ups.setBatteryCount(request.batteryCount());
        ups.setBatteryCapacity(request.batteryCapacity());
        ups.setBackupTime(request.backTime());
        return toResponse(upsRepository.save(ups));

    }

    @Override
    public Page<Object> readProduct(Pageable pageable) {
        // TODO
        return upsRepository.findAll(pageable).map(ups-> toResponse(ups));
    }

    @Override
    public ResponseUps updateProduct(
            Item item,
            ProductRequest productRequest,
            ProductEntity entity) {
        // TODO
        return null;
    }

    @Override
    public Object findById(Integer id) {
        // TODO
        return null;
    }

    @Override
    public void deleteProduct(Integer id) {
        // TODO
    }
}