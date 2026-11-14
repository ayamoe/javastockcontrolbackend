package com.example.stockcontrol.auth;

import com.example.stockcontrol.dto.resquestdto.RequestRole;

public record RegisterRequest (String name,String username,String password,RequestRole requestRole){
    
}
