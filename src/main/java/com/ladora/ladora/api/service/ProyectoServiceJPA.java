package com.ladora.ladora.api.service;

import com.ladora.ladora.api.exception.HandleNotFound;
import com.ladora.ladora.api.model.Proyecto;
import com.ladora.ladora.api.repository.ProyectoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProyectoServiceJPA implements ProyectoService{
    private final ProyectoRepository proyectoRepository;

    @Autowired
    public ProyectoServiceJPA(ProyectoRepository proyectoRepository) {
        this.proyectoRepository = proyectoRepository;
    }

    @Override
    public List<Proyecto> findAll() {
        return proyectoRepository.findAll();
    }

    @Override
    public Proyecto findById(Long id) {
        return proyectoRepository.findById(id)
                .orElseThrow(()->new HandleNotFound("Id de proyecto no encontrado | id: " + id));
    }

    @Override
    public Proyecto save(Proyecto proyecto) {
        return proyectoRepository.save(proyecto);
    }

    @Override
    public Proyecto update(Long id, Proyecto proyecto) {
    Proyecto proyectoActual = proyectoRepository.findById(id)
            .orElseThrow(()->new HandleNotFound("Proyecto no encontrado | id: " + id));
    proyectoActual.setNombre(proyecto.getNombre());
    return proyectoRepository.save(proyectoActual);

    }

    @Override
    public void deleteById(Long id) {
    if(!proyectoRepository.existsById(id)){
        throw new HandleNotFound("Proyecto no encontrado | id: " + id);
    }
    proyectoRepository.deleteById(id);
    }

    @Override
    public List<Proyecto> findByNombre(String nombre) {
        return proyectoRepository.findByNombreContaining(nombre);
    }
}
