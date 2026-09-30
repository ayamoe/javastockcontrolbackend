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

import com.example.stockcontrol.dto.RequestMonitor;
import com.example.stockcontrol.entity.Monitor;
import com.example.stockcontrol.service.MonitorService;


@RestController 
public class MonitorController {
        private final MonitorService monitorService;
        public MonitorController(MonitorService monitorService){
            this.monitorService=monitorService;
        }
         @PostMapping ("api/products/monitor")
         public List<Monitor> setMonitor(@RequestBody List<RequestMonitor> requestMonitor){
               return monitorService.setMonitor(requestMonitor);
         }
         @PutMapping ("api/products/monitor/{id}")
         public Monitor updateMonitor(@RequestBody RequestMonitor requestMonitor,@PathVariable int id){
            return monitorService.updateMonitor(requestMonitor, id);
         }
         @GetMapping ("api/products/monitor")
         public Page<Monitor> getMonitor(@RequestParam (defaultValue="0")int page,@RequestParam (defaultValue="10") int size){
            Pageable pageable=PageRequest.of(page, size);
            return monitorService.getMonitor(pageable);
         }
}
