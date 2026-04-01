package com.eduardo.testdevbackjr.dto.login;

import java.time.LocalDateTime;

import lombok.Data;

@Data
public class LoginResponseDto {

    private String id;

    private String userId;

    private Integer extension;

    private Integer tipoMovimiento;
    
    private LocalDateTime fecha;

}
