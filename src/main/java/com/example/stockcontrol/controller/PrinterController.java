package com.example.stockcontrol.controller;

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
import java.util.List;
import com.example.stockcontrol.dto.RequestPrinter;
import com.example.stockcontrol.entity.Printer;
import com.example.stockcontrol.service.PrinterService;

@RestController
public class PrinterController {
    private final PrinterService printerService;
    public PrinterController(PrinterService printerService){
           this.printerService=printerService;
    }
    @GetMapping ("api/products/printer")
    public Page<Printer> getPrinter(@RequestParam (defaultValue= "0") int page,@RequestParam (defaultValue="20") int size){
        Pageable pageable= PageRequest.of(page, size);
        return printerService.getPrinter(pageable);
    }
    @PostMapping("api/products/printer")
    public List<Printer> addPrinter(@RequestBody List<RequestPrinter>requestPrinter){
        return printerService.addPrinter(requestPrinter);
    }
    @PutMapping ("api/products/printer/{id}")
    public Printer updatePrinter(@RequestBody RequestPrinter requestPrinter,@PathVariable int id){
        return printerService.updatePrinter(requestPrinter, id);
    }

}

