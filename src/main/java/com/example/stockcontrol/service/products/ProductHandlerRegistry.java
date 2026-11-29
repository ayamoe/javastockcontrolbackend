  package com.example.stockcontrol.service.products;

  import java.util.List;
  import java.util.Map;
  import java.util.function.Function;
  import java.util.stream.Collectors;

  import org.springframework.stereotype.Component;

  import com.example.stockcontrol.service.products.handler.ProductHandler;
  @Component 
  // To Get Handler Child of ProductHandler
  public class ProductHandlerRegistry {
    private final Map<String,ProductHandler<?,?,?>> handlers;
    public ProductHandlerRegistry(List<ProductHandler<?,?,?>> listhandler){
      this.handlers=listhandler.stream().collect(Collectors.toMap(ProductHandler::getType,Function.identity()));
    }
    public ProductHandler<?,?,?> getHandler(String type){
      ProductHandler<?,?,?> handler= handlers.get(type);
      if(handler == null){
        throw new RuntimeException("Invalid Product Type");
      }
      return handler;
    }
  }
