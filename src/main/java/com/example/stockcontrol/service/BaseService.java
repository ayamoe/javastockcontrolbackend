package com.example.stockcontrol.service;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.stockcontrol.entity.product.Item;
import com.example.stockcontrol.dto.resquestdto.products.RequestItem;
public abstract class BaseService<T, Integer> {

    public abstract JpaRepository<T, Integer> repository();

    public T save(T entity) {
        return repository().save(entity);
    }

    public T getBYId(Integer id) {
        return repository().findById(id)
                .orElseThrow();
    }

    public void delete(Integer id) {
        repository().deleteById(id);
    }

    public Item createItemObject(RequestItem requestItem){
        Item item=new Item();
       
        item.setName(requestItem.name());
        item.setWarrantyExpiry(requestItem.warrantyexpiry());
        item.setSn(requestItem.sn());
        item.setStatus(requestItem.status());
        item.setCondition(requestItem.condition());
        item.setDate(requestItem.createDate());
        item.setModel(requestItem.model());
        item.setRemarks(requestItem.remarks());
        
        return item;
    }
    public Item updateItem(Item item,RequestItem request){
        item.setName(request.name());
        item.setSn(request.sn());
        item.setModel(request.model());
        item.setCondition(request.condition());
        item.setStatus(request.status());
        item.setWarrantyExpiry(request.warrantyexpiry());
        item.setRemarks(request.remarks());
        return item;
    }
   
}