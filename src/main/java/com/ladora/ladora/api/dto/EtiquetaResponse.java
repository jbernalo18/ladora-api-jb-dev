package com.ladora.ladora.api.dto;

public class EtiquetaResponse {
    private String nombre;
    private String color;

    public EtiquetaResponse() {
    }

    public EtiquetaResponse(String nombre, String color) {
        this.nombre = nombre;
        this.color = color;
    }

    public String getNombre() {
        return nombre;
    }

    public String getColor() {
        return color;
    }
}
