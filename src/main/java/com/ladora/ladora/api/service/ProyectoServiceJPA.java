package com.ladora.ladora.api.service;

import com.ladora.ladora.api.model.Proyecto;

import java.util.List;

public class ProyectoServiceJPA implements ProyectoService{

    @Override
    public List<Proyecto> findAll() {
        return List.of();
    }

    @Override
    public Proyecto findById(Long id) {
        return null;
    }

    @Override
    public Proyecto save(Proyecto proyecto) {
        return null;
    }

    @Override
    public Proyecto update(Long id, Proyecto proyecto) {
        return null;
    }

    @Override
    public void deleteById(Long id) {

    }

    @Override
    public List<Proyecto> findByNombre(String nombre) {
        return List.of();
    }
}
