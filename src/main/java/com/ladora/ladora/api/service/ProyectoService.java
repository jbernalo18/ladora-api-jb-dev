package com.ladora.ladora.api.service;

import com.ladora.ladora.api.model.Proyecto;
import com.ladora.ladora.api.model.Usuario;

import java.util.List;

public interface ProyectoService {
    List<Proyecto> findAll();
    Proyecto findById(Long id);
    Proyecto save(Proyecto proyecto,String correo);
    Proyecto update(Long id, Proyecto proyecto);
    void deleteById(Long id);
    List<Proyecto> findByNombre(String nombre);
    List<Proyecto> findByUsuario(String correo);

}
