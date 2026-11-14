package com.example.stockcontrol.service;



import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Service;

import com.example.stockcontrol.entity.Department;
import com.example.stockcontrol.dto.resquestdto.products.RequestDept;
import com.example.stockcontrol.repository.DeptRepository;
@Service 
public class DeptService extends  BaseService<Department, Integer> {
        private final DeptRepository deptRepository;
        public DeptService(DeptRepository deptRepository){
                this.deptRepository=deptRepository;
        }
        @Override
        public JpaRepository<Department,Integer> repository(){
                return deptRepository;
        }
        public Page<Department> getDepartment(Pageable pageable){
              return deptRepository.findAll(pageable);
        }
        public Department setDepartment(RequestDept requestDept){
                Department dept=new Department(requestDept.name(),requestDept.location());
                return save(dept);
        }
        public Department updateDepartment(int id){
               Department dept= getBYId(id);
               return save(dept);
        }
}
