package com.example.stockcontrol.controller.productcontroller;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.stockcontrol.service.products.ProductReadService;
@RestController 
public class getProductController {
      private ProductReadService productReadService;
      public getProductController(ProductReadService productReadService){
        this.productReadService=productReadService;
      }
       @GetMapping("/api/products/server")
      public Page<Object> getServer(@RequestParam (defaultValue= "0")int page,@RequestParam (defaultValue = "10")int size){
          Pageable pageable = PageRequest.of(page,size);
          return productReadService.readProduct(pageable,"SERVER");
      }
      @GetMapping("/api/products/computer")
      public Page<Object> getComputer(@RequestParam (defaultValue= "0")int page,@RequestParam (defaultValue = "10")int size){
          Pageable pageable = PageRequest.of(page,size);
          return productReadService.readProduct(pageable,"COMPUTER");
      }
      @GetMapping ("/api/products/computerparts")
      public Page<Object> getComputerParts(@RequestParam (defaultValue = "0")int page,@RequestParam (defaultValue = "10")int size){
         Pageable pageable = PageRequest.of(page,size);
          return productReadService.readProduct(pageable,"COMPUTERPARTS");
      }
       @GetMapping ("/api/products/monitor")
       public Page<Object> getMonitor(@RequestParam (defaultValue= "0")int page,@RequestParam (defaultValue = "10")int size){
          Pageable pageable = PageRequest.of(page,size);
          return productReadService.readProduct(pageable,"MONITOR");
      }
      @GetMapping ("/api/products/ups")
       public Page<Object> getUPS(@RequestParam (defaultValue= "0")int page,@RequestParam (defaultValue = "10")int size){
          Pageable pageable = PageRequest.of(page,size);
          return productReadService.readProduct(pageable,"UPS");
      }
      
      @GetMapping ("/api/products/printer")
       public Page<Object> getPrinter(@RequestParam (defaultValue= "0")int page,@RequestParam (defaultValue = "10")int size){
          Pageable pageable = PageRequest.of(page,size);
          return productReadService.readProduct(pageable,"PRINTER");
      }
       @GetMapping ("/api/products/mobiledevice")
       public Page<Object> getMobileDevice(@RequestParam (defaultValue= "0")int page,@RequestParam (defaultValue = "10")int size){
          Pageable pageable = PageRequest.of(page,size);
          return productReadService.readProduct(pageable,"MOBILEDEVICE");
      }
        @GetMapping ("/api/products/networkdevice")
       public Page<Object> getNetworkDevice(@RequestParam (defaultValue= "0")int page,@RequestParam (defaultValue = "10")int size){
          Pageable pageable = PageRequest.of(page,size);
          return productReadService.readProduct(pageable,"NETWORKDEVICE");
      }
      @GetMapping ("/api/products/storagedevice")
       public Page<Object> getStorageDevice(@RequestParam (defaultValue= "0")int page,@RequestParam (defaultValue = "10")int size){
          Pageable pageable = PageRequest.of(page,size);
          return productReadService.readProduct(pageable,"STORAGEDEVICE");
      }
      @GetMapping ("/api/products/cctv")
       public Page<Object> getCctv(@RequestParam (defaultValue= "0")int page,@RequestParam (defaultValue = "10")int size){
          Pageable pageable = PageRequest.of(page,size);
          return productReadService.readProduct(pageable,"CCTV");
      }
        
      @GetMapping ("/api/products/accessory")
       public Page<Object> getAccessory(@RequestParam (defaultValue= "0")int page,@RequestParam (defaultValue = "10")int size){
          Pageable pageable = PageRequest.of(page,size);
          return productReadService.readProduct(pageable,"ACCESSORY");
      }
      @GetMapping ("/api/products/nvrdvr")
       public Page<Object> getNVRDVR(@RequestParam (defaultValue= "0")int page,@RequestParam (defaultValue = "10")int size){
          Pageable pageable = PageRequest.of(page,size);
          return productReadService.readProduct(pageable,"NVRDVR");
      }
      @GetMapping ("/api/products/pabx")
       public Page<Object> getPABX(@RequestParam (defaultValue= "0")int page,@RequestParam (defaultValue = "10")int size){
          Pageable pageable = PageRequest.of(page,size);
          return productReadService.readProduct(pageable,"PABX");
      }
}
