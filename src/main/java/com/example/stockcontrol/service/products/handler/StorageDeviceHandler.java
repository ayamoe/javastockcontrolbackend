package com.example.stockcontrol.service.products.handler;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Component;

import com.example.stockcontrol.dto.responsedto.products.ResponseItem;
import com.example.stockcontrol.dto.responsedto.products.ResponseStorageDevice;
import com.example.stockcontrol.dto.resquestdto.products.ProductRequest;
import com.example.stockcontrol.dto.resquestdto.products.RequestStorageDevice;
import com.example.stockcontrol.entity.product.Item;
import com.example.stockcontrol.entity.product.StorageDevice;
import com.example.stockcontrol.entity.product.assetitem.ProductEntity;
import com.example.stockcontrol.repository.products.StorageDeviceRepository;

@Component 
public class StorageDeviceHandler implements ProductHandler<RequestStorageDevice,StorageDevice,ResponseStorageDevice> {
    private final ItemResponseMapper itemResponseMapper;
    private final StorageDeviceRepository storageDeviceRepository;
    public StorageDeviceHandler (ItemResponseMapper itemResponseMapper,StorageDeviceRepository storageDeviceRepository){
        this.storageDeviceRepository=storageDeviceRepository;
        this.itemResponseMapper=itemResponseMapper;
    }
    @Override 
    public String getType(){
        return "STORAGEDEVICE";
    }
    @Override 
    public ResponseStorageDevice toResponse(StorageDevice storageDevice){
        Item item=storageDevice.getItem();
        ResponseItem responseItem=itemResponseMapper.toResponse(item);
        return new ResponseStorageDevice(
        responseItem,
        storageDevice.getStorageCapacity(),
        storageDevice.getStorageType(),
        storageDevice.getDriveHealth(),
        storageDevice.getInterfaceType()
    );
    }
    @Override 
    public  ResponseStorageDevice saveProduct(Item item,ProductRequest productRequest){
        RequestStorageDevice request=(RequestStorageDevice) productRequest;
        StorageDevice stDevice=new StorageDevice(request.storageCapacity(),request.storageType(),request.driveHealth(),request.interfaceType(),item);
        return toResponse(storageDeviceRepository.save(stDevice));
    }
     @Override
    public Page<Object> readProduct(Pageable pageable) {
        
        return storageDeviceRepository.findAll(pageable).map(stDevice-> toResponse(stDevice));
    }

    @Override
    public ResponseStorageDevice updateProduct(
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
