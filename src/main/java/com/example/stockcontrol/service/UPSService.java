package com.example.stockcontrol.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Service;

import com.example.stockcontrol.dto.RequestUps;
import com.example.stockcontrol.entity.Item;
import com.example.stockcontrol.entity.Ups;
import com.example.stockcontrol.repository.UPSRepository;
@Service
public class UPSService extends BaseService<Ups, Integer> {
    private final UPSRepository upsRepository;
    private final ItemService itemService;
     public UPSService(UPSRepository upsRepository,ItemService itemService){
         this.upsRepository=upsRepository;
         this.itemService=itemService;
         
     }
     @Override 
     protected JpaRepository<Ups,Integer> repository(){
        return upsRepository;
     }

     public Page<Ups> getUPS(Pageable pageable){
        return upsRepository.findAll(pageable);
     }

     public List<Ups> setUPS(List<RequestUps> requestUps){
      List<Ups> ListUps=new ArrayList<>();
      for(RequestUps u: requestUps){
          Item item=itemService.addItem(u.item());
          Ups ups=new Ups(u.watt(),item);
          ListUps.add(ups);
      }
       
       return saveAll(ListUps);
     }
     public Ups updateUPS(RequestUps requestUps,int id){
        Ups ups= getBYId(id);
        itemService.updateItem(requestUps.item(),ups.getItem().getId());

        ups.setWatt(requestUps.watt());

        return save(ups);
     }
     
}
