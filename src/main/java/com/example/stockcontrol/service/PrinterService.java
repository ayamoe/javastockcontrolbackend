package com.example.stockcontrol.service;
import org.springframework.stereotype.Service;

import com.example.stockcontrol.dto.RequestPrinter;
import com.example.stockcontrol.entity.Printer;
import com.example.stockcontrol.entity.Item;
import com.example.stockcontrol.repository.PrinterRepository;
import com.example.stockcontrol.repository.ItemRepository;

@Service 
public class PrinterService {
    private final PrinterRepository printerRepository;
    private final ItemRepository itemRepository;
    
    public PrinterService(PrinterRepository printerRepository,ItemRepository itemRepository){
        this.printerRepository=printerRepository;
        this.itemRepository=itemRepository;

    }
    
    public void AddPrinter(RequestPrinter requestPrinter){
        Item item = new Item(requestPrinter.item().name(),requestPrinter.item().sn(),requestPrinter.item().quanity());
        itemRepository.save(item);
        Printer printer=new Printer(requestPrinter.type(),item);
        printerRepository.save(printer);

    }
}
