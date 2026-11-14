package com.example.stockcontrol.service;
import org.springframework.stereotype.Service;

import com.example.stockcontrol.entity.Permission;
import com.example.stockcontrol.dto.resquestdto.RequestPermissions;
import com.example.stockcontrol.repository.PermissionsRepository;
@Service 
public class PermissionsService {
    private final  PermissionsRepository permissionsRepository; 
   public PermissionsService(PermissionsRepository permissionsRepository){
       this.permissionsRepository=permissionsRepository;
   }
   public void addPermission(RequestPermissions requestPermissions){
      Permission perm = new Permission(requestPermissions.name());
      permissionsRepository.save(perm);
   }
}
