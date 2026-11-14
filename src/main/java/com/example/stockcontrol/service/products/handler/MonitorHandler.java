package com.example.stockcontrol.service.products.handler;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.example.stockcontrol.entity.product.Item;

import com.example.stockcontrol.entity.product.assetitem.ProductEntity;

import com.example.stockcontrol.dto.responsedto.products.ResponseItem;
import com.example.stockcontrol.dto.responsedto.products.ResponseMobileDevice;
import com.example.stockcontrol.dto.responsedto.products.ResponseMonitor;
import com.example.stockcontrol.dto.resquestdto.products.ProductRequest;
import com.example.stockcontrol.dto.resquestdto.products.RequestMonitor;
import com.example.stockcontrol.entity.product.assetitem.Monitor;



import com.example.stockcontrol.repository.products.MobileDeviceRepository;
import com.example.stockcontrol.repository.products.MonitorRepository;


@Service
public class MonitorHandler implements ProductHandler<RequestMonitor, Monitor, ResponseMonitor> {

    private final MonitorRepository monitorRepository;
    private final ItemResponseMapper itemResponseMapper;

    public MonitorHandler(
            MonitorRepository monitorRepository,
            ItemResponseMapper itemResponseMapper) {
        this.monitorRepository=monitorRepository;
        this.itemResponseMapper = itemResponseMapper;
    }

    @Override
    public String getType() {
        // TODO
        return "MONITOR";
    }

    @Override
    public ResponseMonitor toResponse(Monitor monitor) {
          Item item=monitor.getItem();
        ResponseItem responseItem =  itemResponseMapper.toResponse(item);

        return new ResponseMonitor(
            responseItem,
            monitor.getAssetId(),
            monitor.getScreenSize(),
            monitor.getResolution(),
            monitor.getPorts()
            
        );
        
    }

    @Override
    public ResponseMonitor saveProduct(Item item, ProductRequest productRequest) {
           RequestMonitor request= (RequestMonitor) productRequest;
           Monitor monitor = new Monitor();
           monitor.setItem(item);
           monitor.setAssetId(request.assetId());
           monitor.setScreenSize(request.screenSize());
           monitor.setResolution(request.resolution());
           monitor.setPorts(request.port());
           return toResponse(monitorRepository.save(monitor));
    }

    @Override
    public Page<Object> readProduct(Pageable pageable) {
        // TODO
        return monitorRepository.findAll(pageable).map(monitor-> toResponse(monitor));
    }

    @Override
    public ResponseMonitor updateProduct(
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