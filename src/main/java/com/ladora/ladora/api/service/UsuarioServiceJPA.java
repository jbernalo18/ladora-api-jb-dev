package com.ladora.ladora.api.service;

import com.ladora.ladora.api.model.Usuario;

import java.util.List;

public class UsuarioServiceJPA implements UsuarioService{
    @Override
    public List<Usuario> findAll() {
        return List.of();
    }

    @Override
    public Usuario findById(Long id) {
        return null;
    }

    @Override
    public Usuario save(Usuario usuario) {
        return null;
    }

    @Override
    public Usuario update(Long id, Usuario usuario) {
        return null;
    }

    @Override
    public void deleteById(Long id) {

    }

    @Override
    public Usuario findByCorreo(String correo) {
        return null;
    }
}
