package com.example.stockcontrol.service.products.handler;

import org.apache.catalina.connector.Request;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Component;

import com.example.stockcontrol.dto.responsedto.products.ResponseItem;
import com.example.stockcontrol.dto.responsedto.products.ResponseNVRDVR;
import com.example.stockcontrol.dto.resquestdto.products.ProductRequest;
import com.example.stockcontrol.dto.resquestdto.products.RequestNVRDVR;
import com.example.stockcontrol.entity.product.Item;
import com.example.stockcontrol.entity.product.assetitem.NVRDVR;
import com.example.stockcontrol.entity.product.assetitem.ProductEntity;
import com.example.stockcontrol.repository.products.NVRDVRRepository;
@Component 
public class NVRDVRHandler implements ProductHandler<RequestNVRDVR,NVRDVR,ResponseNVRDVR>{
        private final ItemResponseMapper itemResponseMapper;
        private  final NVRDVRRepository nvrdvrRepository;
        public NVRDVRHandler(ItemResponseMapper itemResponseMapper,NVRDVRRepository nvrdvrRepository){
            this.itemResponseMapper=itemResponseMapper;
            this.nvrdvrRepository=nvrdvrRepository;
        }
        @Override 
        public String getType(){
            return "NVRDVR";
        }
        @Override 
        public ResponseNVRDVR toResponse(NVRDVR nvrdvr){
             Item item=nvrdvr.getItem();
             ResponseItem responseItem=itemResponseMapper.toResponse(item);
             return new ResponseNVRDVR(
                responseItem,
                nvrdvr.getAssetId(),
                nvrdvr.getChannelCapacity(),
                nvrdvr.getHddCapacity(),
                nvrdvr.getHddCount(),
                nvrdvr.getNetWorkPort(),
                nvrdvr.getBrand()

             );
        }
        @Override 
        public ResponseNVRDVR saveProduct(Item item,ProductRequest productRequest){
            RequestNVRDVR request = (RequestNVRDVR) productRequest;
            NVRDVR nvrdvr=new NVRDVR(request.assetId(),request.channelCapacity(),request.hddCapacity(),request.hddCount(),request.netWorkPort(),request.brand(),item);
            return toResponse(nvrdvrRepository.save(nvrdvr));

        }
          @Override
        public Page<Object> readProduct(Pageable pageable) {
            
            return nvrdvrRepository.findAll(pageable).map(netwokdevice -> toResponse(netwokdevice));
        }

        @Override
        public ResponseNVRDVR updateProduct(
                Item item,
                ProductRequest productRequest,
                ProductEntity entity) {
            
            return null;
        }

        @Override
        public Object findById(Integer id) {
            
            return nvrdvrRepository.findById(id).orElseThrow(()-> new RuntimeException("CCTV is not found"));
        }

        @Override
        public void deleteProduct(Integer id) {
            // TODO
        }
}
