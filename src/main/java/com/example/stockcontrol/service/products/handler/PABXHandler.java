package com.example.stockcontrol.service.products.handler;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Component;

import com.example.stockcontrol.dto.responsedto.products.ResponseItem;
import com.example.stockcontrol.dto.responsedto.products.ResponseNVRDVR;
import com.example.stockcontrol.dto.responsedto.products.ResponsePABX;
import com.example.stockcontrol.dto.resquestdto.products.ProductRequest;
import com.example.stockcontrol.dto.resquestdto.products.RequestPABX;
import com.example.stockcontrol.entity.product.Item;
import com.example.stockcontrol.entity.product.assetitem.PABX;
import com.example.stockcontrol.entity.product.assetitem.ProductEntity;
import com.example.stockcontrol.repository.products.PABXRepository;
@Component 
public class PABXHandler implements ProductHandler<RequestPABX,PABX,ResponsePABX> {
    private final ItemResponseMapper itemResponseMapper;
    private final PABXRepository pabxRepository;
    public PABXHandler(ItemResponseMapper itemResponseMapper,PABXRepository pabxRepository){
        this.itemResponseMapper=itemResponseMapper;
        this.pabxRepository=pabxRepository;
    }
    @Override 
    public String getType(){
        return "PABX";
    }
    @Override 
    public ResponsePABX toResponse(PABX pabx){
        Item item=pabx.getItem();
        ResponseItem responseItem= itemResponseMapper.toResponse(item);

        return new ResponsePABX(
            responseItem,
            pabx.getAssetId(),
            pabx.getExtNumber()
        );
    }
    @Override 
    public ResponsePABX saveProduct (Item item,ProductRequest productRequest){
        RequestPABX request=(RequestPABX) productRequest;
        PABX pabx=new PABX(request.assetId(),request.extNumber(),item);
        return toResponse(pabxRepository.save(pabx));
    }
     @Override
        public Page<Object> readProduct(Pageable pageable) {
            
            return pabxRepository.findAll(pageable).map(pabx-> toResponse(pabx));
        }

        @Override
        public ResponsePABX updateProduct(
                Item item,
                ProductRequest productRequest,
                ProductEntity entity) {
            
            return null;
        }

        @Override
        public Object findById(Integer id) {
            
            return pabxRepository.findById(id).orElseThrow(()-> new RuntimeException("CCTV is not found"));
        }

        @Override
        public void deleteProduct(Integer id) {
            // TODO
        }
}
