package com.example.stockcontrol.service.products.handler;


import org.springframework.stereotype.Service;

import com.example.stockcontrol.entity.product.Item;
import com.example.stockcontrol.dto.responsedto.products.ResponseItem;
@Service
public class ItemResponseMapper {
       public ResponseItem toResponse(Item item){
          return new ResponseItem(
            item.getName(),
            item.getSn(),
            item.getModel(),
            item.getCondition(),
            item.getStatus(),
            item.getWarrantyExpiry(),
            item.getRemarks(),
            item.getDate()
          );
       }
}
