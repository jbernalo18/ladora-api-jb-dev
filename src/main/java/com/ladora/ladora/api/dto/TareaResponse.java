package com.ladora.ladora.api.dto;

import com.ladora.ladora.api.model.Etiqueta;
import com.ladora.ladora.api.model.Tarea;
import com.ladora.ladora.api.model.enums.Estado;
import com.ladora.ladora.api.model.enums.Prioridad;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

public class TareaResponse {
    private Long id;
    private String nombre;
    private String descripcion;
    private Estado estado;
    private String asignadoA;
    private LocalDate fechaLimite;
    private Prioridad prioridad;
    private List<EtiquetaResponse> etiquetas;
    private Long proyectoId;


    public TareaResponse() {
    }

    public TareaResponse(Long id, String nombre, String descripcion, Estado estado, String asignadoA, LocalDate fechaLimite, Prioridad prioridad, List<EtiquetaResponse> etiquetas, Long proyectoId) {
        this.id = id;
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.estado = estado;
        this.asignadoA = asignadoA;
        this.fechaLimite = fechaLimite;
        this.prioridad = prioridad;
        this.etiquetas = etiquetas;
        this.proyectoId = proyectoId;
    }

    public static TareaResponse fromEntity(Tarea tarea){
        return new TareaResponse(
                tarea.getId(), tarea.getNombre(), tarea.getDescripcion(), tarea.getEstado(), tarea.getAsignadoA(), tarea.getFechaLimite(),tarea.getPrioridad(),
                tarea.getEtiquetas().stream()
                .map(etiqueta -> new EtiquetaResponse(
                        etiqueta.getNombre(),
                        etiqueta.getColor()
                ))
                        .collect(Collectors.toList()),tarea.getProyecto().getId()
        );
    }

    public Long getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public Estado getEstado() {
        return estado;
    }

    public String getAsignadoA() {
        return asignadoA;
    }

    public LocalDate getFechaLimite() {
        return fechaLimite;
    }

    public Prioridad getPrioridad() {
        return prioridad;
    }

    public Long getProyectoId() {
        return proyectoId;
    }

    public List<EtiquetaResponse> getEtiquetas() {
        return etiquetas;
    }
}
