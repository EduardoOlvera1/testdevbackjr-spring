package com.eduardo.testdevbackjr.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.eduardo.testdevbackjr.model.Login;

public interface LoginRepository extends JpaRepository<Login, String>{

    Optional<Login> findTopByOrderByFechaDesc();

    List<Login> findByUserIdOrderByFechaAsc(String userId);
    
}
