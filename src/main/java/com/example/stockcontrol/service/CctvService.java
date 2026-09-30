package com.example.stockcontrol.service;
import java.util.ArrayList;
import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Service;

import com.example.stockcontrol.dto.RequestCCTV;
import com.example.stockcontrol.entity.Cctv;
import com.example.stockcontrol.entity.Item;
import com.example.stockcontrol.repository.CctvRepository;

import jakarta.transaction.Transactional;
@Service 
public class CctvService extends BaseService <Cctv, Integer>{
     private final CctvRepository cctvRepository;
     private final ItemService itemService;
     public CctvService (CctvRepository cctvRepository,ItemService itemService){
        this.cctvRepository=cctvRepository;
        this.itemService=itemService;
     }
     @Override 
     protected JpaRepository<Cctv,Integer> repository(){
      return cctvRepository;
     }

     public Page<Cctv> getCctv(Pageable pageAble){
        return cctvRepository.findAll(pageAble);
     }
     
     @Transactional 
     public List<Cctv> setCctv(List<RequestCCTV> requestCCTVs){
      List<Cctv> listCctv= new ArrayList<>();
      for(RequestCCTV requestCCTV : requestCCTVs ){
             Item item=itemService.addItem(requestCCTV.item());
             Cctv cctv = new Cctv(requestCCTV.name(),item);

             listCctv.add(cctv);
      }
     

      return saveAll(listCctv);
     }
     @Transactional 
     public Cctv updateCctv(RequestCCTV requestCCTV,int id){

       Cctv cctv = getBYId(id);
       
       itemService.updateItem(requestCCTV.item(),cctv.getItem().getId());
       cctv.setType(requestCCTV.name());

       return save(cctv);
     }
}