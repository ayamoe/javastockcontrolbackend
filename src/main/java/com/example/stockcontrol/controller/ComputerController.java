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
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.stockcontrol.dto.RequestComputer;
import com.example.stockcontrol.entity.Computer;
import com.example.stockcontrol.service.ComputerService;



@RestController
public class ComputerController{
    
    private final ComputerService computerService;

    public ComputerController(ComputerService  computerService) {
        this.computerService = computerService;
    
    }
    @GetMapping ("api/products/computer")
    public Page<Computer> getComputer(@RequestParam (defaultValue= "0")int page,@RequestParam (defaultValue = "10")int size){
        Pageable pageable= PageRequest.of(page, size);
        return computerService.getComputer(pageable);
    }
    @PutMapping ("api/products/computer/{id}")
    public Computer updateComputer(@RequestBody RequestComputer requestComputer,@PathVariable int id){
       return computerService.updateComputer(requestComputer, id);
     }
    @PostMapping("/api/products/computer")
    public List<Computer> addItem(@RequestBody List<RequestComputer> requestComputer) {       
       return computerService.addComputer(requestComputer);
    }
}