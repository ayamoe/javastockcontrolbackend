package com.example.stockcontrol.service;

import org.springframework.stereotype.Service;

import com.example.stockcontrol.dto.AssignRolePermission;
import com.example.stockcontrol.dto.RequestRole;
import com.example.stockcontrol.entity.Permission;
import com.example.stockcontrol.entity.Role;
import com.example.stockcontrol.repository.PermissionsRepository;
import com.example.stockcontrol.repository.RoleRepository;


@Service
public class RoleService {
     private final RoleRepository roleRepository;
     private final PermissionsRepository permissionsRepository;
     public RoleService(RoleRepository roleRepository,PermissionsRepository permissionsRepository){
        this.roleRepository=roleRepository;
        this.permissionsRepository=permissionsRepository;
     }
     
     public Role addRole(RequestRole RequestRole){
        Role role=new Role(RequestRole.name());
        roleRepository.save(role);
        return role;
     }
     public void assignRolepermission(AssignRolePermission assignRolePermission){
          Role role = roleRepository.findByName(assignRolePermission.rolename()).get();
          Permission perm = permissionsRepository.findByName(assignRolePermission.permissionName()).get();
          role.getPermissions().add(perm);
          roleRepository.save(role);

     }
}