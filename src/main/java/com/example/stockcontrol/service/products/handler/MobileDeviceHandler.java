package com.example.stockcontrol.service.products.handler;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;


import com.example.stockcontrol.entity.product.Item;

import com.example.stockcontrol.entity.product.assetitem.ProductEntity;

import com.example.stockcontrol.dto.responsedto.products.ResponseItem;
import com.example.stockcontrol.dto.responsedto.products.ResponseMobileDevice;
import com.example.stockcontrol.dto.resquestdto.products.ProductRequest;
import com.example.stockcontrol.dto.resquestdto.products.RequestMobileDevice;

import com.example.stockcontrol.entity.product.assetitem.MobileDevice;
import com.example.stockcontrol.repository.products.MobileDeviceRepository;


@Service
public class MobileDeviceHandler implements ProductHandler<RequestMobileDevice, MobileDevice, ResponseMobileDevice> {

    private final MobileDeviceRepository mobileDeviceRepository;
    private final ItemResponseMapper itemResponseMapper;

    public MobileDeviceHandler(
            MobileDeviceRepository mobileDeviceRepository,
            ItemResponseMapper itemResponseMapper) {
        this.mobileDeviceRepository= mobileDeviceRepository;
        this.itemResponseMapper = itemResponseMapper;
    }

    @Override
    public String getType() {
        // TODO
        return "MOBILEDEVICE";
    }

    @Override
    public ResponseMobileDevice toResponse(MobileDevice mobileDevice) {
          Item item=mobileDevice.getItem();
        ResponseItem responseItem =  itemResponseMapper.toResponse(item);

        return new ResponseMobileDevice(
            responseItem,
            mobileDevice.getAssetId(),
            mobileDevice.getDeviceType(),
            mobileDevice.getOperatingSystem(),
            mobileDevice.getRam(),
            mobileDevice.getImei()
            
        );
        
    }

    @Override
    public ResponseMobileDevice saveProduct(Item item, ProductRequest productRequest) {
        RequestMobileDevice request=(RequestMobileDevice) productRequest;
        MobileDevice mobile = new MobileDevice();
        mobile.setItem(item);
        mobile.setAssetId(request.assetId());
        mobile.setDeviceType(request.deviceType());
        mobile.setOperatingSystem(request.operationSystem());
        mobile.setRam(request.ram());
        mobile.setImei(request.imei());
        return toResponse(mobileDeviceRepository.save(mobile));
    }

    @Override
    public Page<Object> readProduct(Pageable pageable) {
        // TODO
        return mobileDeviceRepository.findAll(pageable).map(mobileDevice -> toResponse(mobileDevice));
    }

    @Override
    public ResponseMobileDevice updateProduct(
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