package com.example.stockcontrol.service;



import java.util.List;

import org.springframework.stereotype.Service;

import com.example.stockcontrol.entity.Users;
import com.example.stockcontrol.repository.UsersRepository;

@Service 
public class UserService {
     private final UsersRepository usersRepository;
     public UserService(UsersRepository usersRepository){
        this.usersRepository = usersRepository;
     }
     public List<Users> getUser(){
       return usersRepository.findAll();
     }
}
