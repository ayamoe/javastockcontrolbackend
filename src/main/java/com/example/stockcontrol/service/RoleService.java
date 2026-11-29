package com.example.stockcontrol.service;

import org.springframework.stereotype.Service;

import com.example.stockcontrol.entity.Permission;
import com.example.stockcontrol.entity.Role;
import com.example.stockcontrol.dto.resquestdto.AssignRolePermission;
import com.example.stockcontrol.dto.resquestdto.RequestRole;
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
     
     public Role addRole(RequestRole requestRole){
          if (roleRepository.existsByName(requestRole.name())) {
        return roleRepository.findByName(requestRole.name()).orElseThrow();
            }

        Role role=new Role(requestRole.name());
        roleRepository.save(role);
        return role;
     }
    public void assignRolepermission(
    AssignRolePermission request
) {
    Role role = roleRepository.findByName(request.rolename())
        .orElseThrow(() ->
            new RuntimeException("Role not found")
        );

    Permission permission = permissionsRepository
        .findByName(request.permissionName())
        .orElseThrow(() ->
            new RuntimeException("Permission not found")
        );

    role.getPermissions().add(permission);

    roleRepository.save(role);
}
}