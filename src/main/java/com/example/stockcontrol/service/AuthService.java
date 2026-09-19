package com.example.stockcontrol.service;

import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.example.stockcontrol.auth.LoginRequest;
import com.example.stockcontrol.auth.LoginResponse;
import com.example.stockcontrol.auth.RegisterRequest;
import com.example.stockcontrol.entity.Users;
import com.example.stockcontrol.repository.UsersRepository;
import com.example.stockcontrol.security.JwtService;


@Service 
public class AuthService {
      private final UsersRepository usersRepository;
      private final PasswordEncoder passwordEncoder;
      private final JwtService jwtService;
      private final AuthenticationManager authenticationManager;
    
      public AuthService(UsersRepository usersRepository,PasswordEncoder passwordEncoder,JwtService jwtService,AuthenticationManager authenticationManager){
        this.usersRepository=usersRepository;
        this.passwordEncoder=passwordEncoder;
        this.jwtService=jwtService;
        this.authenticationManager=authenticationManager;
        
      };
      public LoginResponse Login(LoginRequest request){
        Authentication authentication = authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(request.username(),request.password()));
        UserDetails user=(UserDetails)authentication.getPrincipal();
        String token=jwtService.generateToken(user);
        return new LoginResponse(token);
      }
      public Users register(RegisterRequest request){
        if(usersRepository.findByUsername(request.username()).isPresent()){
            throw new RuntimeException("username Already Exists");
        } 
        Users user=new Users(request.name(),request.role(),request.username(),request.password());
        user.setName(request.name());
        user.setUsername(request.username());
        String encodepassword= passwordEncoder.encode(request.password());
        user.setPassword(encodepassword);
        user.setRole(request.role());
        return usersRepository.save(user);
      }
}
