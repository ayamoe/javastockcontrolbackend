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
import com.example.stockcontrol.entity.Role;
import com.example.stockcontrol.entity.Users;
import com.example.stockcontrol.repository.UsersRepository;
import com.example.stockcontrol.security.JwtService; 


@Service 
public class AuthService {
      private final UsersRepository usersRepository;
      private final PasswordEncoder passwordEncoder;
      private final JwtService jwtService;
      private final AuthenticationManager authenticationManager;
      private final RoleService roleService;
    
      public AuthService(UsersRepository usersRepository,RoleService roleService,PasswordEncoder passwordEncoder,JwtService jwtService,AuthenticationManager authenticationManager){
        this.usersRepository=usersRepository;
        this.passwordEncoder=passwordEncoder;
        this.jwtService=jwtService;
        this.authenticationManager=authenticationManager;
        this.roleService=roleService;
        
      };
      
      public LoginResponse Login(LoginRequest request){
        System.out.println("1. Before authenticate");

        Authentication authentication = authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(request.username(),request.password()));
        System.out.println("2. After authenticate");
        UserDetails user=(UserDetails)authentication.getPrincipal();

        System.out.println("3. After Userdetails");
        String token=jwtService.generateToken(user);

        return new LoginResponse(token);
      }
      
      public Users register(RegisterRequest request){
        if(usersRepository.findByUsername(request.username()).isPresent()){
            throw new RuntimeException("username Already Exists");
        } 
        
        Role role = roleService.addRole(request.requestRole()); // Add to Role Database and return Role Object
        
        Users user=new Users(request.name(),request.username(),request.password(),role);
        user.setName(request.name());
        user.setUsername(request.username());
        String encodepassword= passwordEncoder.encode(request.password());
        user.setPassword(encodepassword);
       
        return usersRepository.save(user);
      }
}
