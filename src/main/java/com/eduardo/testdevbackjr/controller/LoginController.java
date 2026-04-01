package com.eduardo.testdevbackjr.controller;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.eduardo.testdevbackjr.dto.login.CreateLoginDto;
import com.eduardo.testdevbackjr.dto.login.LoginResponseDto;
import com.eduardo.testdevbackjr.dto.login.UpdateLoginDto;
import com.eduardo.testdevbackjr.services.LoginService;

@RestController @RequestMapping("/logins")
public class LoginController {

    private final LoginService loginService;

    public LoginController(
        LoginService loginService
    ) {
        this.loginService = loginService;
    }

    @GetMapping
    public List<LoginResponseDto> getAll() {
        return loginService.getAll();
    }

    @PostMapping
    public LoginResponseDto create(@RequestBody CreateLoginDto createLoginDto) {
        return loginService.create(createLoginDto);
    }

    @PutMapping("/{id}")
    public LoginResponseDto update(@PathVariable String id, @RequestBody UpdateLoginDto updateLoginDto) {
        return loginService.update(id, updateLoginDto);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable String id) {
        loginService.delete(id);
    }

}
