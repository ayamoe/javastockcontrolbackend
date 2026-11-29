    package com.example.stockcontrol.controller.productcontroller;
    import org.springframework.web.bind.annotation.PostMapping;
    import org.springframework.web.bind.annotation.RequestBody;

    import org.springframework.web.bind.annotation.RestController;

    import com.example.stockcontrol.dto.resquestdto.products.RequestAccessories;
    import com.example.stockcontrol.dto.resquestdto.products.RequestCCTV;
import com.example.stockcontrol.dto.resquestdto.products.RequestCable;
import com.example.stockcontrol.dto.resquestdto.products.RequestPrinter;

    import com.example.stockcontrol.dto.resquestdto.products.RequestComputer;
import com.example.stockcontrol.dto.resquestdto.products.RequestComputerParts;
import com.example.stockcontrol.dto.resquestdto.products.RequestITTOOLS;
import com.example.stockcontrol.dto.resquestdto.products.RequestMobileDevice;
    import com.example.stockcontrol.dto.resquestdto.products.RequestMonitor;
import com.example.stockcontrol.dto.resquestdto.products.RequestNVRDVR;
import com.example.stockcontrol.dto.resquestdto.products.RequestNetworkDevice;
import com.example.stockcontrol.dto.resquestdto.products.RequestPABX;
import com.example.stockcontrol.dto.resquestdto.products.RequestServer;
import com.example.stockcontrol.dto.resquestdto.products.RequestStorageDevice;
import com.example.stockcontrol.dto.resquestdto.products.RequestTV;
import com.example.stockcontrol.dto.resquestdto.products.RequestUps;
    import com.example.stockcontrol.service.products.ProductCreateService;
    @RestController 
    public class createProductController  {
        private final ProductCreateService productCreateService;
        public createProductController(ProductCreateService productCreateService){
            this.productCreateService=productCreateService;
        }
        @PostMapping ("/api/products/server")
        public Object createServerController(@RequestBody RequestServer server){
            return productCreateService.saveProduct(server,"SERVER");
        }
        @PostMapping ("/api/products/computer")
        public Object createComputerController(@RequestBody RequestComputer computer){
            return productCreateService.saveProduct(computer,"COMPUTER");
        }
        @PostMapping ("/api/products/computerparts")
        public Object createComputerPartController(@RequestBody RequestComputerParts computerParts){
            return productCreateService.saveProduct(computerParts, "COMPUTERPARTS");
        }
        @PostMapping ("/api/products/monitor")
        public Object createMonitorController(@RequestBody RequestMonitor monitor){
            return productCreateService.saveProduct(monitor,"MONITOR");
        }
        @PostMapping ("/api/products/ups")
        public Object createUpsController(@RequestBody RequestUps ups){
            return productCreateService.saveProduct(ups,"UPS");
        }
        
        @PostMapping ("/api/products/printer")
        public Object createPrinterController(@RequestBody RequestPrinter printer){ 
            return productCreateService.saveProduct(printer,"PRINTER");
        }
        @PostMapping ("/api/products/accessory")
        public Object createAccessoryController(@RequestBody RequestAccessories accessory){
            return productCreateService.saveProduct(accessory,"ACCESSORY");
        }  
        @PostMapping ("/api/products/cctv")
        public Object createCctvController(@RequestBody RequestCCTV cctv){
            return productCreateService.saveProduct(cctv,"CCTV");
        }
        @PostMapping ("/api/products/mobiledevice")
        public Object createMobileDeviceController(@RequestBody RequestMobileDevice mobileDevice){
            return productCreateService.saveProduct(mobileDevice,"MOBILEDEVICE");
        }
        @PostMapping ("/api/products/networkdevice")
        public Object createNetworkDeviceController(@RequestBody RequestNetworkDevice networkDevice){
            return productCreateService.saveProduct(networkDevice,"NETWORKDEVICE");
        }
         @PostMapping ("/api/products/storagedevice")
        public Object createStorageDeviceController(@RequestBody RequestStorageDevice storageDevice){
            return productCreateService.saveProduct(storageDevice,"STORAGEDEVICE");
        }
        @PostMapping ("/api/products/tv")
        public Object createTVController(@RequestBody RequestTV tv){
            return productCreateService.saveProduct(tv,"TV");
        }
          @PostMapping ("/api/products/nvrdvr")
        public Object createNVRDVRController(@RequestBody RequestNVRDVR nvrdvr){
            return productCreateService.saveProduct(nvrdvr,"NVRDVR");
        }
          @PostMapping ("/api/products/pabx")
        public Object createPABXController(@RequestBody RequestPABX pabx){
            return productCreateService.saveProduct(pabx,"PABX");
        }
        @PostMapping ("/api/products/ittools")
        public Object createITTOOLSController(@RequestBody RequestITTOOLS tools){
            return productCreateService.saveITTOOLS(tools);
        }
        @PostMapping ("/api/products/cable")
        public Object createCableController(@RequestBody RequestCable cable){
            return productCreateService.saveCable(cable);
        }
        
    
    }
