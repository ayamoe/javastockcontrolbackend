package com.example.stockcontrol.service;
import org.springframework.stereotype.Service;

import com.example.stockcontrol.dto.RequestComputer;
import com.example.stockcontrol.entity.Computer;
import  com.example.stockcontrol.entity.Item;
import com.example.stockcontrol.repository.ComputerRepository;
import com.example.stockcontrol.repository.ItemRepository;
@Service 
public class ComputerService {
    private ItemRepository itemRepository;
    private ComputerRepository computerRepository;

    public ComputerService(ComputerRepository computerRepository,ItemRepository itemRepository){
           this.computerRepository=computerRepository;
           this.itemRepository=itemRepository;
    }
    public void addComputer(RequestComputer requestComputer){
      Item item = new Item("Dell Laptop", "DL001", 5 );
      itemRepository.save(item);
      Computer computer=new Computer(4,"i5","256GB",4 ,"Laptop",item);
      computerRepository.save(computer);
    }
}
