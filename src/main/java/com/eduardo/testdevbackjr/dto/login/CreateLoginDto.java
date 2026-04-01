package com.eduardo.testdevbackjr.dto.login;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class CreateLoginDto {
    
    @NotNull(message="User ID es requerido")
    private String userId;

    @NotNull(message="Extension es requerida")
    private Integer extension;

    @NotNull(message="Tipo de movimiento es requerido")
    private Integer tipo_movimiento;

    // @NotNull(message="Fecha es requerida") @DateTimeFormat(pattern = "yyyy-MM-dd") @PastOrPresent(message="La fecha no puede ser futura")
    // private LocalDate fecha;

}
