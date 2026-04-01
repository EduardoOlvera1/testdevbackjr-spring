package com.eduardo.testdevbackjr.dto.login;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class UpdateLoginDto {
    
    @NotNull(message="La extension es requerida")
    private Integer extension;

}
