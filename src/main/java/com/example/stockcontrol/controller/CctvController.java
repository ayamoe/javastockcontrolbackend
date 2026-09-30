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
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.stockcontrol.dto.RequestCCTV;
import com.example.stockcontrol.entity.Cctv;
import com.example.stockcontrol.service.CctvService;

@RestController 
@RequestMapping ("/api/products/cctv")
public class CctvController {
    private final CctvService cctvService;
         public CctvController(CctvService cctvService){
             this.cctvService=cctvService;
         }
      @PostMapping
      public List<Cctv> setCctv(@RequestBody List<RequestCCTV> requestCCTV){
         return  cctvService.setCctv(requestCCTV);
      }
      @PutMapping ("/{id}")
      public Cctv updateCctv(@RequestBody RequestCCTV requestCCTV,@PathVariable  int id){
        return cctvService.updateCctv(requestCCTV, id);
      }
      @GetMapping
      public Page<Cctv> getCctv( @RequestParam(defaultValue = "0") int page, @RequestParam(defaultValue = "10") int size) { 
        Pageable pageable = PageRequest.of(page, size); 
        return cctvService.getCctv(pageable); 
      }
      
}
