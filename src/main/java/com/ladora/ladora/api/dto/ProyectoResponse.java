package com.ladora.ladora.api.dto;


import com.ladora.ladora.api.model.Proyecto;

public class ProyectoResponse {
    private Long id;
    private String nombre;

    public ProyectoResponse(Long id, String nombre) {
        this.id = id;
        this.nombre = nombre;
    }

    public static ProyectoResponse fromEntity(Proyecto proyecto){
        return new ProyectoResponse(proyecto.getId(), proyecto.getNombre());
    }

    public Long getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }
}
