package com.ladora.ladora.api.dto;

import com.ladora.ladora.api.model.Proyecto;
import com.ladora.ladora.api.model.Usuario;

import java.util.List;
import java.util.stream.Collectors;

public class UsuarioResponse {
    private Long id;
    private String nombre;
    private String correo;
    private List<Long> proyectoIds;
    public UsuarioResponse() {
    }

    public UsuarioResponse(Long id, String nombre, String correo, List<Long> proyectoIds) {
        this.id = id;
        this.nombre = nombre;
        this.correo = correo;
        this.proyectoIds = proyectoIds;
    }

    public static UsuarioResponse fromEntity(Usuario usuario){
        return new UsuarioResponse(
                usuario.getId(),
                usuario.getNombre(),
                usuario.getCorreo(),
                usuario.getProyectos()
                        .stream()
                        .map(Proyecto::getId)
                        .collect(Collectors.toList())
        );
    }
    public Long getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public String getCorreo() {
        return correo;
    }

    public List<Long> getProyectoIds() {
        return proyectoIds;
    }
}
