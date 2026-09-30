package com.example.stockcontrol.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.stockcontrol.entity.Users;

public interface UsersRepository extends JpaRepository<Users, Integer>{
   
   Optional<Users> findByUsername(String username);
   
}
