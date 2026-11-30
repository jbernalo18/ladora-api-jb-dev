package com.ladora.ladora.api.dto;

import com.ladora.ladora.api.model.Tarea;
import com.ladora.ladora.api.model.enums.Estado;
import com.ladora.ladora.api.model.enums.Prioridad;

import java.time.LocalDate;

public class TareaRequest {
    private String nombre;
    private String descripcion;
    private Estado estado;
    private String asignadoA;
    private LocalDate fechaLimite;
    private Prioridad prioridad;
    private Long proyectoId;

    public TareaRequest() {
    }

    public TareaRequest(String nombre, String descripcion, Estado estado, String asignadoA, LocalDate fechaLimite, Prioridad prioridad, Long proyectoId) {
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.estado = estado;
        this.asignadoA = asignadoA;
        this.fechaLimite = fechaLimite;
        this.prioridad = prioridad;
        this.proyectoId = proyectoId;
    }

    public Tarea toEntity(){
        Tarea tarea = new Tarea();
        tarea.setNombre(this.nombre);
        tarea.setDescripcion(this.descripcion);
        tarea.setEstado(this.estado);
        tarea.setAsignadoA(this.asignadoA);
        tarea.setFechaLimite(this.fechaLimite);
        tarea.setPrioridad(this.prioridad);
        return tarea;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public Estado getEstado() {
        return estado;
    }

    public void setEstado(Estado estado) {
        this.estado = estado;
    }

    public String getAsignadoA() {
        return asignadoA;
    }

    public void setAsignadoA(String asignadoA) {
        this.asignadoA = asignadoA;
    }

    public LocalDate getFechaLimite() {
        return fechaLimite;
    }

    public void setFechaLimite(LocalDate fechaLimite) {
        this.fechaLimite = fechaLimite;
    }

    public Prioridad getPrioridad() {
        return prioridad;
    }

    public void setPrioridad(Prioridad prioridad) {
        this.prioridad = prioridad;
    }

    public Long getProyectoId() {
        return proyectoId;
    }

    public void setProyectoId(Long proyectoId) {
        this.proyectoId = proyectoId;
    }
}
