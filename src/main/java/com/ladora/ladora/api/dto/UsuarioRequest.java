package com.ladora.ladora.api.dto;

import com.ladora.ladora.api.model.Usuario;

public class UsuarioRequest {
    private String nombre;
    private String correo;
    private String contrasenia;


    public UsuarioRequest() {
    }

    public UsuarioRequest(String nombre, String correo, String contrasenia, Long proyectoId) {
        this.nombre = nombre;
        this.correo = correo;
        this.contrasenia = contrasenia;

    }

    public Usuario toEntity(){
        Usuario usuario = new Usuario();
        usuario.setNombre(this.nombre);
        usuario.setCorreo(this.correo);
        usuario.setContrasenia(this.contrasenia);
        return usuario;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }

    public String getContrasenia() {
        return contrasenia;
    }

    public void setContrasenia(String contrasenia) {
        this.contrasenia = contrasenia;
    }


}
