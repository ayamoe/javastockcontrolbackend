package com.example.stockcontrol.service.products.handler;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import com.example.stockcontrol.entity.product.Item;
import com.example.stockcontrol.entity.product.assetitem.ProductEntity;
import com.example.stockcontrol.dto.resquestdto.products.ProductRequest;
// Parent Handler 
public interface ProductHandler<R extends ProductRequest,E extends ProductEntity,T> {
    String getType();
    T saveProduct(Item item,ProductRequest request);

    Page<Object> readProduct(Pageable pageable);

    T updateProduct(Item item,ProductRequest request,ProductEntity entity);

    T toResponse(E entity);
    Object findById(Integer id);
    void deleteProduct(Integer id);

}
