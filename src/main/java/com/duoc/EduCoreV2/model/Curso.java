package com.duoc.EduCoreV2.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.NotBlank;

import java.time.LocalDate;

// es la clase que sera una tabla en la BD
@Entity
public class Curso {
    //PK de mi tabla
    @Id
    //id auto incremental
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @NotBlank(message = "El rut no puede estar vacio")
    private String rut;
    @NotBlank(message = "El nombre del estudiante no puede estar vacio")
    private String estudiante;
    @NotBlank(message = "El Curso del estudiante no puede estar vacio")
    private String curso;
    @NotBlank(message = "el estado no puede estar vacio")
    private String estado;
    private LocalDate fecha ;


    public Curso (){

    }

    public Curso(Long id, String rut, String estudiante, String curso, String estado, LocalDate fecha) {
        this.id = id;
        this.rut = rut;
        this.estudiante = estudiante;
        this.curso = curso;
        this.estado = estado;
        this.fecha = fecha;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getRut() {
        return rut;
    }

    public void setRut(String rut) {
        this.rut = rut;
    }

    public String getEstudiante() {
        return estudiante;
    }

    public void setEstudiante(String estudiante) {
        this.estudiante = estudiante;
    }

    public String getCurso() {
        return curso;
    }

    public void setCurso(String curso) {
        this.curso = curso;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public LocalDate getFecha() {
        return fecha;
    }

    public void setFecha(LocalDate fecha) {
        this.fecha = fecha;
    }
}
