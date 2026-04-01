package com.eduardo.testdevbackjr.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.eduardo.testdevbackjr.dto.login.ReportLoginDto;
import com.eduardo.testdevbackjr.services.LoginService;

@RestController
@RequestMapping("/reports")
public class ReportController { // responsabilidades individuales: esta clase se encarga exclusivamente de manejar las solicitudes relacionadas con los reportes, delegando toda la lógica de negocio al LoginService, lo que facilita el mantenimiento y la escalabilidad del código
    
    private final LoginService loginService;

    public ReportController(LoginService loginService) {
        this.loginService = loginService;
    }

    @GetMapping("/logins") // outputs csv file
    public ResponseEntity<byte[]> getLoginReport() {

        List<ReportLoginDto> report = loginService.getReport();

        StringBuilder csv = new StringBuilder();
        csv.append("Usuario,Nombre Completo,Area,Total Horas Trabajadas\n");
        for (ReportLoginDto dto : report) {
            csv.append(String.format("%s,%s,%s,%d\n",
                dto.getUsuario(),
                dto.getNombreCompleto(),
                dto.getArea(),
                dto.getTotalHorasTrabajadas()
            ));
        }

        byte[] reportBytes = csv.toString().getBytes();

        return ResponseEntity.ok()
                .header("Content-Disposition", "attachment; filename=login_report.csv")
                .body(reportBytes);
    }

}
