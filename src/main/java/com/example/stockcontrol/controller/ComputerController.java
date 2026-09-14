package com.example.stockcontrol.controller;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.stockcontrol.service.ComputerService;



@RestController
public class ComputerController {

    private final ComputerService computerService;

    public ComputerController(ComputerService  computerService) {
        this.computerService = computerService;
    }

    @PostMapping("/computer")
    public String addItem() {
        computerService.addComputer();
        return "computer Save";
    }
}