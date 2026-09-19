package com.example.stockcontrol.security;

import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.example.stockcontrol.entity.Users;
import com.example.stockcontrol.repository.UsersRepository;


@Service 
public class CustomUsersDetailsService implements UserDetailsService{
    private final UsersRepository usersRepository;
    public CustomUsersDetailsService(UsersRepository usersRepository){
          this.usersRepository=usersRepository;
    }
    @Override
    public UserDetails loadUserByUsername(String username){
        Users users= usersRepository.findByUsername(username).orElseThrow(()->new UsernameNotFoundException("Username is not found"));
         return org.springframework.security.core.userdetails.User.builder().username(users.getUsername()).password(users.getPassword()).roles(users.getRole()).build();
 
    }
}
