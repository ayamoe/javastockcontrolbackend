package com.example.stockcontrol.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.stockcontrol.entity.Users;
import com.example.stockcontrol.service.UserService;
@RestController 
public class UserController {
          private final UserService userService;
          public UserController(UserService userService){
            this.userService=userService;
          }
          @GetMapping ("api/auth/users")
          public List<Users> getUser(){
            return userService.getUser();
          }

}
