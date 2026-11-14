package com.example.stockcontrol.service.products.handler;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.example.stockcontrol.entity.product.Item;

import com.example.stockcontrol.entity.product.assetitem.ProductEntity;

import com.example.stockcontrol.dto.responsedto.products.ResponseItem;
import com.example.stockcontrol.dto.responsedto.products.ResponseServer;

import com.example.stockcontrol.dto.resquestdto.products.ProductRequest;

import com.example.stockcontrol.dto.resquestdto.products.RequestServer;
import com.example.stockcontrol.entity.product.assetitem.Server;



import com.example.stockcontrol.repository.products.ServerRepositroy;


@Service
public class ServerHandler implements ProductHandler<RequestServer, Server, ResponseServer> {

    private final ServerRepositroy serverRepository;
    private final ItemResponseMapper itemResponseMapper;

    public ServerHandler(
            ServerRepositroy serverRepository,
            ItemResponseMapper itemResponseMapper) {
        this.serverRepository = serverRepository;
        this.itemResponseMapper = itemResponseMapper;
    }

    @Override
    public String getType() {

        return "SERVER";
    }

    @Override
    public ResponseServer toResponse(Server server) {
          Item item=server.getItem();
        ResponseItem responseItem =  itemResponseMapper.toResponse(item);

        return new ResponseServer(
            responseItem,
            server.getAssetId(),
            server.getServerType(),
            server.getCpu(),
            server.getCpuCount(),
            server.getRam(),
            server.getStorageCapacity(),
            server.getRaidType(),
            server.getOperatingSystem(),
            server.getIpAddress(),
            server.getHostName()
           
          
        );
        
    }

    @Override
    public ResponseServer  saveProduct(Item item, ProductRequest productRequest) {
         RequestServer request= (RequestServer) productRequest;
         Server server=new Server();
         server.setItem(item);
         server.setAssetId(request.assetId());
         server.setCpu(request.cpu());
         server.setCpuCount(request.cpuCount());
         server.setRam(request.ram());
         server.setOperatingSystem(request.operatingSystem());
         server.setRaidType(request.raidType());
         server.setIpAddress(request.ipAddress());
         server.setHostName(request.hostName());
        return toResponse(serverRepository.save(server));
    }

    @Override
    public Page<Object> readProduct(Pageable pageable) {
        // TODO
        return serverRepository.findAll(pageable).map(server-> toResponse(server));
    }

    @Override
    public ResponseServer  updateProduct(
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