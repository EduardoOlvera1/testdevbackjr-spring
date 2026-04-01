package com.eduardo.testdevbackjr.dto.login;

import java.time.LocalDateTime;

import lombok.Data;

@Data
public class LoginResponseDto { // lo utilizo para devolver la información del login al cliente, no expongo la entidad Login directamente para evitar problemas de seguridad y para tener un control total sobre la información que se devuelve al cliente

    private String id;

    private String userId;

    private Integer extension;

    private Integer tipoMovimiento;
    
    private LocalDateTime fecha;

}
