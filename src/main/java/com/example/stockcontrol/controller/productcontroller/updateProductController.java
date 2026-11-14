package com.example.stockcontrol.controller.productcontroller;

import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.stockcontrol.dto.resquestdto.products.RequestComputer;
import com.example.stockcontrol.service.products.ProductUpdateService;
@RestController 
public class updateProductController {
        private ProductUpdateService productUpdateService;
        public updateProductController(ProductUpdateService productUpdateService){
            this.productUpdateService=productUpdateService;
        }
        @PutMapping ("api/products/computer/{id}")
        public void updateComputer(@RequestBody RequestComputer computer,@PathVariable int id){
            productUpdateService.updateProduct(computer, id, "COMPUTER");
        }

}
