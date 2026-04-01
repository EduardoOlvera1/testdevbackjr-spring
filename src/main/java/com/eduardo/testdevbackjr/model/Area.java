package com.eduardo.testdevbackjr.model;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Data
@Entity @Table(name = "areas")
public class Area {
    
    @Id @GeneratedValue(strategy=GenerationType.AUTO)
    String id;

    @Column(nullable=false)
    String nombre;

    @Column(nullable=false)
    Integer status;

    @Column(nullable=false)
    LocalDateTime fecha_creacion;

}
