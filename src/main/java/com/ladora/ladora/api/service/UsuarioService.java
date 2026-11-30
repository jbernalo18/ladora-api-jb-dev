package com.ladora.ladora.api.service;

import com.ladora.ladora.api.model.Usuario;

import java.util.List;

public interface UsuarioService {
    List<Usuario> findAll();
    Usuario findById(Long id);
    Usuario save(Usuario usuario);
    Usuario update(Long id, Usuario usuario);
    void deleteById(Long id);
    Usuario findByCorreo(String correo);
}
