package com.example.stockcontrol.controller;


import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.stockcontrol.dto.RequestItem;
import com.example.stockcontrol.entity.Item;
import com.example.stockcontrol.service.ItemService;

@RestController
@RequestMapping("/api/products/items")
public class ItemController {

    private final ItemService itemService;
    
    public ItemController(ItemService itemService) {
        this.itemService = itemService;
    }
    @GetMapping("/status")
    public List<Object[]> getItemStatus() {
    return itemService.getItemStatus();
}
    @GetMapping
    public Page<Item> getItem(@RequestParam (defaultValue="0")int page,@RequestParam (defaultValue="10")int size){    
           Pageable pageable= PageRequest.of(page, size);
        return itemService.getItem(pageable);
    }

    @PostMapping
    public  List<Item> addItems(@RequestBody List<RequestItem> requestItem) {
        return itemService.addItems(requestItem);
    }
    @PutMapping("/{id}")
    public Item updateItem(@RequestBody RequestItem requestItem,@PathVariable Long id){
       return itemService.updateItem(requestItem,id);
    }

}