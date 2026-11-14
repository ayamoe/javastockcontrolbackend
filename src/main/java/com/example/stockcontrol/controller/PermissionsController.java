package com.example.stockcontrol.controller;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.stockcontrol.dto.resquestdto.RequestPermissions;
import com.example.stockcontrol.service.PermissionsService;



@RestController 
public class PermissionsController {
  private  PermissionsService permissionsService;
  public PermissionsController(PermissionsService permissionsService){
    this.permissionsService=permissionsService;
  }
 @PostMapping ("/permission")
 public void addService(@RequestBody RequestPermissions requestPermissions){
       permissionsService.addPermission(requestPermissions);
 }

}
