package com.example.stockcontrol.service;
import org.springframework.stereotype.Service;

import com.example.stockcontrol.entity.Item;
import com.example.stockcontrol.repository.ItemRepository;

@Service 
public class ItemService {
  private final ItemRepository itemRepository;

  public ItemService(ItemRepository itemRepository){
     this.itemRepository = itemRepository;
  } 
  public void addItem(){
    Item item = new Item( "Dell Laptop", "DL001", 5 ); 
    itemRepository.save(item);
  }
}
