package com.example.stockcontrol.controller;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.stockcontrol.dto.resquestdto.AssignRolePermission;
import com.example.stockcontrol.service.RoleService;

@RestController 
public class RolePermissionController {
    private  RoleService roleService;
    public RolePermissionController(RoleService roleService){
      this.roleService=roleService;
    }
    @PostMapping("/api/auth/rolepermission")
      public void assignRolePermission(@RequestBody AssignRolePermission assignRolePermission){
          roleService.assignRolepermission(assignRolePermission);
      }
}
