package com.ladora.ladora.api.dto;

import com.ladora.ladora.api.model.Proyecto;

public class ProyectoRequest {
    private String nombre;

    public ProyectoRequest() {
    }

    public ProyectoRequest(String nombre) {
        this.nombre = nombre;
    }

    public Proyecto toEntity(){
        Proyecto proyecto = new Proyecto();
        proyecto.setNombre(this.nombre);
        return  proyecto;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
}

