package com.eduardo.testdevbackjr.model;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.Data;

@Entity @Data
@Table(name = "users")
public class User {

    @Id
    @GeneratedValue(strategy=GenerationType.AUTO)
    private String id;

    @Column(nullable=false)
    private String login;

    @Column(nullable=false)
    private String nombres;

    @Column(nullable=false)
    private String apellido_paterno;

    @Column(nullable=false)
    private String apellido_materno;

    @Column(nullable=false)
    private String password;

    @Column(nullable=false)
    private Integer tipo;

    @Column(nullable=false)
    private Integer status;

    @Column(nullable=false)
    private String fecha_creacion;

    @ManyToOne(fetch = FetchType.LAZY)
    private Area area;

    @Column(nullable=false)
    private LocalDateTime last_login_attempt;

}