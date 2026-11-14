package com.example.stockcontrol.service;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Service;

import com.example.stockcontrol.dto.resquestdto.RequestAssignment;
import com.example.stockcontrol.entity.Assignment;
import com.example.stockcontrol.entity.Department;
import com.example.stockcontrol.entity.product.Item;

import com.example.stockcontrol.repository.AssignmentRepository;
import com.example.stockcontrol.repository.DeptRepository;
import com.example.stockcontrol.repository.products.ItemRepository;
@Service 
public class AssignmentService extends BaseService<Assignment, Integer> {
       private final AssignmentRepository assignmentRepository;
       private final ItemRepository itemRepository;
       private final DeptRepository deptRepository;
       public AssignmentService(AssignmentRepository assignmentRepository,ItemRepository itemRepository,DeptRepository deptRepository){
            this.assignmentRepository=assignmentRepository;
            this.itemRepository=itemRepository;
            this.deptRepository=deptRepository;
       }
       @Override 
       public JpaRepository<Assignment,Integer> repository(){
          return assignmentRepository;
       }
       public Assignment setAssignment(RequestAssignment requestAssignment,Long id){
         Item item=itemRepository.findById(id).get();
         Department dept=deptRepository.findById(1).get();
         Assignment assign=new Assignment(requestAssignment.quantity(),requestAssignment.AssignId()
        ,requestAssignment.date(),requestAssignment.transferUser(),requestAssignment.receiveUser(),
        requestAssignment.type(),requestAssignment.remarks(),dept,item);
       
        return save(assign);
     }
}
