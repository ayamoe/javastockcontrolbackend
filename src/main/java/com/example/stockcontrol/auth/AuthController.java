package com.example.stockcontrol.auth;

import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.stockcontrol.security.JwtService;
import com.example.stockcontrol.service.AuthService;


 @RestController 
 @RequestMapping("/api/login")
public class AuthController {
     private final JwtService jwtService;
     private final AuthenticationManager authenticationManager;
     private final AuthService authService; //User Add Service

     public AuthController(AuthenticationManager authenticationManager,JwtService jwtService,AuthService authService){
        this.jwtService=jwtService;
        this.authenticationManager=authenticationManager;
        this.authService=authService;
     }
     @PostMapping("/login")
     public LoginResponse login(@RequestBody LoginRequest request){
        Authentication authentication = authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(request.username(),request.password()));
        UserDetails user=(UserDetails)authentication.getPrincipal();
        String token=jwtService.generateToken(user);
        return new LoginResponse(token);
     };
     @PostMapping ("/register")
     public RegisterResponse register(@RequestBody RegisterRequest request ){
        authService.register(request);
       return new RegisterResponse("Dkj") ;
     }
}
