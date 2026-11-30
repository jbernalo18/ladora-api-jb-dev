package com.ladora.ladora.api.service;

import com.ladora.ladora.api.exception.HandleNotFound;
import com.ladora.ladora.api.model.Proyecto;
import com.ladora.ladora.api.model.Usuario;
import com.ladora.ladora.api.repository.ProyectoRepository;
import com.ladora.ladora.api.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProyectoServiceJPA implements ProyectoService{
    private final ProyectoRepository proyectoRepository;
    private final UsuarioRepository usuarioRepository;


    @Autowired
    public ProyectoServiceJPA(ProyectoRepository proyectoRepository, UsuarioRepository usuarioRepository) {
        this.proyectoRepository = proyectoRepository;
        this.usuarioRepository = usuarioRepository;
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
    public Proyecto save(Proyecto proyecto, String correo) {
        Usuario usuario = usuarioRepository.findByCorreoIgnoreCase(correo)
                .orElseThrow(() -> new HandleNotFound("Usuario no encontrado | correo: " + correo));
        proyecto.setUsuario(usuario);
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

    @Override
    public List<Proyecto> findByUsuario(String correo) {
        return proyectoRepository.findByUsuario_Correo(correo);
    }
}
