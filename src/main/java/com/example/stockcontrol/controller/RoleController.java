package com.example.stockcontrol.controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.stockcontrol.dto.resquestdto.RequestRole;
import com.example.stockcontrol.service.RoleService;



@RestController 
public class RoleController {
      private  RoleService roleService;
      public RoleController(RoleService roleService){
        this.roleService=roleService;
      }
      @PostMapping ("api/auth/role")
      public void addRoleService(@RequestBody RequestRole role){
         roleService.addRole(role);
      }
     
}
