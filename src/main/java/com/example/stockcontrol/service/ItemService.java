package com.example.stockcontrol.service;
import java.util.ArrayList;
import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.example.stockcontrol.dto.RequestItem;
import com.example.stockcontrol.entity.Item;
import com.example.stockcontrol.repository.ItemRepository;

@Service 
public class ItemService {
  private final ItemRepository itemRepository;
  private final ActivityLogService activitylogService;

  public ItemService(ItemRepository itemRepository,ActivityLogService activitylogService){
     this.itemRepository = itemRepository;
     this.activitylogService=activitylogService;
  }
      public List<Object[]> getItemStatus(){
        return itemRepository.getProductStatusCount();
      }
      public Page<Item> getItem(Pageable pageable){
          return itemRepository.findAll(pageable);
      } 
      public Item addItem(RequestItem requestItem){
        Item item = new Item(requestItem.itemId(),requestItem.name(),requestItem.sn(),requestItem.quantity(),requestItem.status());
        itemRepository.save(item);
        activitylogService.addActivity(item.getId(), "", "");
        return item;
      }
      public List<Item> addItems(List<RequestItem> requestItem){
        List<Item> listItem=new ArrayList<>();
        for(RequestItem item : requestItem){
            Item i=new Item(item.itemId(),item.name(),item.sn(),item.quantity(),item.status());
            listItem.add(i);
           
        }
         
        List<Item> saveItems= itemRepository.saveAll(listItem);
        // To Record Save IN ActivityLog Table
        for(Item i : saveItems){
           activitylogService.addActivity(i.getId(), "Add Item", "");
        }
        return saveItems;
      }
      public Item updateItem(RequestItem requestItem,Long id){
        Item item = itemRepository.findById(id).get();
          
        item.setName(requestItem.name());
        item.setSN(requestItem.sn());
        item.setQuantity(requestItem.quantity());
        item.setStatus(requestItem.status());
        item.setItemId(requestItem.itemId());

        itemRepository.save(item);
        activitylogService.addActivity(item.getId(), "Update Item", "");
        return item;
      }

}
