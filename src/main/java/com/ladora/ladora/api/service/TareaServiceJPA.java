package com.ladora.ladora.api.service;

import com.ladora.ladora.api.model.Tarea;

import java.util.List;

public class TareaServiceJPA implements TareaService {
    @Override
    public List<Tarea> findAll() {
        return List.of();
    }

    @Override
    public Tarea findById(Long id) {
        return null;
    }

    @Override
    public Tarea save(Tarea tarea) {
        return null;
    }

    @Override
    public Tarea update(Long id, Tarea tarea) {
        return null;
    }

    @Override
    public void deleteById(Long id) {

    }

    @Override
    public List<Tarea> findByNombre(String nombre) {
        return List.of();
    }
}
