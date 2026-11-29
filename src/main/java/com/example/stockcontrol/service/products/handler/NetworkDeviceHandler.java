package com.example.stockcontrol.service.products.handler;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Component;

import com.example.stockcontrol.dto.responsedto.products.ResponseItem;
import com.example.stockcontrol.dto.responsedto.products.ResponseNetworkDevice;
import com.example.stockcontrol.dto.resquestdto.products.ProductRequest;
import com.example.stockcontrol.dto.resquestdto.products.RequestNetworkDevice;
import com.example.stockcontrol.entity.product.Item;
import com.example.stockcontrol.entity.product.assetitem.NetworkDevice;
import com.example.stockcontrol.entity.product.assetitem.ProductEntity;
import com.example.stockcontrol.repository.products.NetworkDeviceRepository;
@Component 
public class NetworkDeviceHandler implements ProductHandler<RequestNetworkDevice,NetworkDevice,ResponseNetworkDevice> {
    private final NetworkDeviceRepository networkDeviceRepository;
    private final ItemResponseMapper itemResponseMapper;

    public NetworkDeviceHandler(NetworkDeviceRepository networkDeviceRepository,ItemResponseMapper itemResponseMapper) {
        this.networkDeviceRepository= networkDeviceRepository;
        this.itemResponseMapper = itemResponseMapper;
    }

    @Override
    public String getType() {
        return "NETWORKDEVICE";
    }

    @Override
    public ResponseNetworkDevice toResponse(NetworkDevice networkDevice) {
          Item item=networkDevice.getItem();
          ResponseItem responseItem =  itemResponseMapper.toResponse(item);

        return new ResponseNetworkDevice(
            responseItem,
            networkDevice.getAssetId(),
            networkDevice.getManagementType(),
            networkDevice.getPortCount(),
            networkDevice.getPortSpeed(),
            networkDevice.getMacAddress(),
            networkDevice.getFirmwareVersion(),
            networkDevice.getDeviceType()
        );
        
    }

    @Override
    public ResponseNetworkDevice saveProduct(Item item, ProductRequest productRequest) {
         RequestNetworkDevice request= (RequestNetworkDevice) productRequest;
         NetworkDevice netDevice= new NetworkDevice();
         netDevice.setAssetId(request.assetId());
         netDevice.setDeviceType(request.deviceType());
         netDevice.setFirmwareVersion(request.firmwareVersion());
         netDevice.setMacAddress(request.macAddress());
         netDevice.setManagementType(request.managementType());
         netDevice.setPortCount(request.portCount());
         netDevice.setPortSpeed(request.portSpeed());
         netDevice.setItem(item);
        
        return toResponse(networkDeviceRepository.save(netDevice));
    }

    @Override
    public Page<Object> readProduct(Pageable pageable) {
        
        return networkDeviceRepository.findAll(pageable).map(netwokdevice -> toResponse(netwokdevice));
    }

    @Override
    public ResponseNetworkDevice updateProduct(
            Item item,
            ProductRequest productRequest,
            ProductEntity entity) {
        
        return null;
    }

    @Override
    public Object findById(Integer id) {
        
        return networkDeviceRepository.findById(id).orElseThrow(()-> new RuntimeException("CCTV is not found"));
    }

    @Override
    public void deleteProduct(Integer id) {
        // TODO
    }
}
