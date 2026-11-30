package com.ladora.ladora.api.model;


import jakarta.persistence.*;

@Entity
@Table(name="etiquetas")
public class Etiqueta {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String nombre;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name="tarea_id", nullable = false)
    private Tarea tarea;

    public Etiqueta() {
    }

    public Etiqueta(Long id, String nombre, Tarea tarea) {
        this.id = id;
        this.nombre = nombre;
        this.tarea = tarea;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public Tarea getTarea() {
        return tarea;
    }

    public void setTarea(Tarea tarea) {
        this.tarea = tarea;
    }
}
