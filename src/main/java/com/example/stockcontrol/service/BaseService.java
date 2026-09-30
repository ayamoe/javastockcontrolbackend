package com.example.stockcontrol.service;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

abstract class BaseService<T,ID> {
        protected abstract JpaRepository<T,ID> repository();

        

        protected T getBYId(ID id){
            return repository().findById(id).orElseThrow();
        }
        protected T save(T entity){
            return repository().save(entity);
        }
        protected List<T> saveAll(List<T> entitys){
           return repository().saveAll(entitys);
        }
}
