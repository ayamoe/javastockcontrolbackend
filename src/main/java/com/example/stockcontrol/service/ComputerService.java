package com.example.stockcontrol.service;
import java.util.ArrayList;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Service;
import java.util.List;
import com.example.stockcontrol.dto.RequestComputer;
import com.example.stockcontrol.entity.Computer;
import com.example.stockcontrol.entity.Item;
import com.example.stockcontrol.repository.ComputerRepository;

import  jakarta.transaction.Transactional;
@Service 
public class ComputerService extends BaseService<Computer,Integer>{
    private final ComputerRepository computerRepository;
    private final ItemService itemService;
   

    public ComputerService(ComputerRepository computerRepository,ItemService itemService){
           this.computerRepository=computerRepository;
           this.itemService=itemService;
    }
    @Override 
    protected JpaRepository <Computer,Integer> repository(){
      return computerRepository;
    }

    
    public Page<Computer> getComputer(Pageable pageable){
      return computerRepository.findAll(pageable);
    }

    @Transactional 
    public List<Computer> addComputer(List<RequestComputer> requestComputers){
       List<Computer> listComputer=new ArrayList<>();
       for(RequestComputer requestComputer : requestComputers){
               Item item = itemService.addItem(requestComputer.item());

               Computer computer=new Computer(requestComputer.ram(),requestComputer.cpu(),requestComputer.ssd(),requestComputer.graphic(),requestComputer.type(),item);
              listComputer.add(computer);
       }
  
      return saveAll(listComputer);
    }
    @Transactional 
    public Computer updateComputer(RequestComputer requestComputer, int id){
        Computer computer= getBYId(id);

        itemService.updateItem(requestComputer.item(),computer.getItem().getId());
        
        computer.setCpu(requestComputer.cpu());
        computer.setGraphic(requestComputer.graphic());
        computer.setRam(requestComputer.ram());
        computer.setSsd(requestComputer.ssd());
        computer.setType(requestComputer.type());
        return save(computer);
    }
}
