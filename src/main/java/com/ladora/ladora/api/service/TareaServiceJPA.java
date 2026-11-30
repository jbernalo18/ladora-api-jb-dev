package com.ladora.ladora.api.service;

import com.ladora.ladora.api.exception.HandleNotFound;
import com.ladora.ladora.api.model.Etiqueta;
import com.ladora.ladora.api.model.Proyecto;
import com.ladora.ladora.api.model.Tarea;
import com.ladora.ladora.api.repository.TareaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TareaServiceJPA implements TareaService {
    private final TareaRepository tareaRepository;
    private final ProyectoService proyectoService;


    @Autowired
    public TareaServiceJPA(TareaRepository tareaRepository,ProyectoService proyectoService) {
        this.tareaRepository = tareaRepository;
        this.proyectoService = proyectoService;
    }

    @Override
    public List<Tarea> findAll() {
        return tareaRepository.findAll() ;
    }

    @Override
    public Tarea findById(Long id) {
        return tareaRepository.findById(id)
                .orElseThrow(()->new HandleNotFound("Id de tarea no encontrado | id: " + id));
    }

    @Override
    public Tarea save(Tarea tarea,Long proyectoId) {
        Proyecto proyecto = proyectoService.findById(proyectoId);
        tarea.setProyecto(proyecto);
        return tareaRepository.save(tarea);
    }

    @Override
    public Tarea update(Long id, Tarea tarea) {
        Tarea tareaExistente = tareaRepository.findById(id)
                .orElseThrow(()->new HandleNotFound("Id de tarea no encontrado | id: " + id));
        if(tarea.getNombre()!=null){
        tareaExistente.setNombre(tarea.getNombre());}

        if(tarea.getDescripcion()!=null){
        tareaExistente.setDescripcion(tarea.getDescripcion());}

        if(tarea.getEstado()!=null){
        tareaExistente.setEstado(tarea.getEstado());}

        if(tarea.getAsignadoA()!=null){
        tareaExistente.setAsignadoA(tarea.getAsignadoA());}

        if(tarea.getFechaLimite()!=null){
        tareaExistente.setFechaLimite(tarea.getFechaLimite());}

        if(tarea.getPrioridad()!=null){
        tareaExistente.setPrioridad(tarea.getPrioridad());}

        if (tarea.getEtiquetas() != null) {
            tareaExistente.getEtiquetas().clear();
            for(Etiqueta etiqueta:tarea.getEtiquetas()){
                etiqueta.setTarea(tareaExistente);
                tareaExistente.getEtiquetas().add(etiqueta);
            }
        }
        return tareaRepository.save(tareaExistente) ;
    }

    @Override
    public void deleteById(Long id) {
        if(!tareaRepository.existsById(id)){
            throw new HandleNotFound("Tarea no encontrada | id: " + id);
        }
        tareaRepository.deleteById(id);
    }

    @Override
    public List<Tarea> findByNombre(String nombre) {
        return tareaRepository.findByNombreContaining(nombre);
    }
}
