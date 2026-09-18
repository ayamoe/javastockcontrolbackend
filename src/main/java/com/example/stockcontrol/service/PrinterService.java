package com.example.stockcontrol.service;
import com.example.stockcontrol.dto.RequestPrinter;
import com.example.stockcontrol.entity.Printer;


import com.example.stockcontrol.repository.PrinterRepository;

public class PrinterService {
    private final PrinterRepository printerRepository;
    public PrinterService(PrinterRepository printerRepository){
        this.printerRepository=printerRepository;
    }
    public void AddPrinter(RequestPrinter requestPrinter){
        Item
        Printer printer=new Printer(requestPrinter.type());
        printerRepository.save(printer);
    }
}
