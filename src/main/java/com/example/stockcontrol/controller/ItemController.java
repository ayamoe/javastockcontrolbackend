package com.example.stockcontrol.controller;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestBody;
import com.example.stockcontrol.dto.RequestItem;
import com.example.stockcontrol.service.ItemService;

@RestController
public class ItemController {

    private final ItemService itemService;
    
    public ItemController(ItemService itemService) {
        this.itemService = itemService;
    }

    @PostMapping("/items")
    public void addItem(@RequestBody RequestItem requestItem) {
  
        itemService.addItem(requestItem);
    }
}