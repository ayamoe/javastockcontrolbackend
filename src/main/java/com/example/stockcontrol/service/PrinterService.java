package com.example.stockcontrol.service;
import java.util.ArrayList;
import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.example.stockcontrol.dto.RequestPrinter;
import com.example.stockcontrol.entity.Item;
import com.example.stockcontrol.entity.Printer;
import com.example.stockcontrol.repository.PrinterRepository;


@Service 
public class PrinterService {
    private final PrinterRepository printerRepository;
    private final  ItemService itemService;

    public PrinterService(PrinterRepository printerRepository,ItemService itemService){
        this.printerRepository=printerRepository;
        this.itemService=itemService;    

    }
    public Page<Printer> getPrinter(Pageable pageable){
        return printerRepository.findAll(pageable);
    }
    public List<Printer> addPrinter(List<RequestPrinter> requestPrinter){

        List<Printer> listPrinter=new ArrayList<>();
        for(RequestPrinter requestprinter: requestPrinter){
            Item item = itemService.addItem(requestprinter.item());
            Printer printer= new Printer(requestprinter.type(),item);
            listPrinter.add(printer);
        }
        
        return printerRepository.saveAll(listPrinter);
    }
    public Printer updatePrinter(RequestPrinter requestPrinter,int id){
        System.out.println("id");
        Printer printer= printerRepository.findById(id).get();
        itemService.updateItem(requestPrinter.item(),printer.getItem().getId());
        printer.setType(requestPrinter.type());
        return printerRepository.save(printer);
    }
}
