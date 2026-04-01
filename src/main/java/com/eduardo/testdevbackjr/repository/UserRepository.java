package com.eduardo.testdevbackjr.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.eduardo.testdevbackjr.model.User;

public interface UserRepository extends JpaRepository<User, String> {
    
}
