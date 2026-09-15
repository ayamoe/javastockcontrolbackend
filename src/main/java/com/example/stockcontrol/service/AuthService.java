package com.example.stockcontrol.service;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.example.stockcontrol.auth.RegisterRequest;
import com.example.stockcontrol.entity.Users;
import com.example.stockcontrol.repository.UsersRepository;


@Service 
public class AuthService {
      private final UsersRepository usersRepository;
      private final PasswordEncoder passwordEncoder;
      public AuthService(UsersRepository usersRepository,PasswordEncoder passwordEncoder){
        this.usersRepository=usersRepository;
        this.passwordEncoder=passwordEncoder;
      };
      public Users register(RegisterRequest request){
        if(usersRepository.findByUsername(request.username()).isPresent()){
            throw new RuntimeException("username Already Exists");
        } 
        Users user=new Users("Aye Aye","admin","ayeaye","DMH");
        user.setName(request.name());
        user.setUsername(request.username());
        String encodepassword= passwordEncoder.encode(request.password());
        user.setPassword(encodepassword);
        user.setRole(request.role());
        return usersRepository.save(user);
      }
}
