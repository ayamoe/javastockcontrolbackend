package com.example.stockcontrol.service;
import org.springframework.stereotype.Service;

import com.example.stockcontrol.dto.RequestComputer;
import com.example.stockcontrol.entity.Computer;
import  com.example.stockcontrol.entity.Item;
import com.example.stockcontrol.repository.ComputerRepository;
import com.example.stockcontrol.repository.ItemRepository;

import jakarta.transaction.Transactional;
@Service 
public class ComputerService {
    private ItemRepository itemRepository;
    private ComputerRepository computerRepository;
    private ItemService itemService;

    public ComputerService(ComputerRepository computerRepository,ItemRepository itemRepository,ItemService itemService){
           this.computerRepository=computerRepository;
           this.itemRepository=itemRepository;
           this.itemService=itemService;
    }
    @Transactional 
    public void addComputer(RequestComputer requestComputer){
      Item item = itemService.addItem(requestComputer.item());
      Computer computer=new Computer(requestComputer.ram(),requestComputer.cpu(),requestComputer.ssd(),requestComputer.graphic(),requestComputer.type(),item);
      computerRepository.save(computer);
    }
}
