package com.example.stockcontrol.service;
import org.springframework.stereotype.Service;

import com.example.stockcontrol.dto.RequestItem;
import com.example.stockcontrol.entity.Item;
import com.example.stockcontrol.repository.ItemRepository;

@Service 
public class ItemService {
  private final ItemRepository itemRepository;

  public ItemService(ItemRepository itemRepository){
     this.itemRepository = itemRepository;
  } 
  public Item addItem(RequestItem requestItem){
    Item item = new Item(requestItem.name(),requestItem.sn(),requestItem.quanity());
    itemRepository.save(item);
    return item;
  }
}
