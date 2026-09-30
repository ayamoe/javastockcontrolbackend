package com.example.stockcontrol.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Service;

import com.example.stockcontrol.dto.RequestMonitor;
import com.example.stockcontrol.entity.Item;
import com.example.stockcontrol.entity.Monitor;
import com.example.stockcontrol.repository.MonitorRepository;
@Service
public class MonitorService extends BaseService<Monitor, Integer> {
        private final MonitorRepository monitorRepository;
        private final ItemService itemService;
        public MonitorService(MonitorRepository monitorRepository,ItemService itemService){
            this.monitorRepository=monitorRepository;
            this.itemService=itemService;
        }
        @Override 
        protected JpaRepository<Monitor,Integer> repository(){
          return monitorRepository;
        }
        public Page<Monitor> getMonitor(Pageable pageable){
          return  monitorRepository.findAll(pageable);
        }
        public List<Monitor> setMonitor(List<RequestMonitor> requestMonitors){
          List<Monitor> listMonitor=new ArrayList<>();
          
          for(RequestMonitor requestMonitor : requestMonitors){
                 Item item=itemService.addItem(requestMonitor.item());
                 Monitor monitor=new Monitor(requestMonitor.resolution(),item);

                 listMonitor.add(monitor);
          }
          
           
            return monitorRepository.saveAll(listMonitor);
        }
        public Monitor updateMonitor(RequestMonitor requestMonitor,int id){
            Monitor monitor = monitorRepository.findById(id).get();
            itemService.updateItem(requestMonitor.item(), monitor.getItem().getId());
            monitor.setResolution(requestMonitor.resolution());
            return monitorRepository.save(monitor);
        }
}
