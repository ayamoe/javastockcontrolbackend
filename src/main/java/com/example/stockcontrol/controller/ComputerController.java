package com.example.stockcontrol.controller;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.stockcontrol.dto.RequestComputer;
import com.example.stockcontrol.service.ComputerService;




@RestController
public class ComputerController{
    
    private final ComputerService computerService;

    public ComputerController(ComputerService  computerService) {
        this.computerService = computerService;
    
    }

    @PostMapping("/api/products/computer")
    public void addItem(@RequestBody RequestComputer requestComputer) {       
        computerService.addComputer(requestComputer);
    }
}