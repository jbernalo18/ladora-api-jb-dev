package com.ladora.ladora.api.service;

import com.ladora.ladora.api.model.Tarea;


import java.util.List;

public interface TareaService {
    List<Tarea> findAll();
    Tarea findById(Long id);
    Tarea save(Tarea tarea, Long id);
    Tarea update(Long id, Tarea tarea);
    void deleteById(Long id);
    List<Tarea> findByNombre(String nombre);
}
