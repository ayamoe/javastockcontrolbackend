package com.example.stockcontrol.auth;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.stockcontrol.service.AuthService;

 @RestController 
 @RequestMapping("/api/login")
public class AuthController {
     private final AuthService authService;
     public AuthController(AuthService authService){
            this.authService=authService;
     }
     
     @PostMapping("/login")
     public LoginResponse LoginRequest(@RequestBody LoginRequest request){
       return  authService.Login(request);
     };
     @PostMapping ("/register")
     public RegisterResponse Register(@RequestBody RegisterRequest request ){
        authService.register(request);
       return new RegisterResponse("Dkj") ;
     }
}
