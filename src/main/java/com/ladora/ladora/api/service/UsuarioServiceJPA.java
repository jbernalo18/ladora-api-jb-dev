package com.ladora.ladora.api.service;

import com.ladora.ladora.api.exception.HandleNotFound;
import com.ladora.ladora.api.model.Usuario;
import com.ladora.ladora.api.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class UsuarioServiceJPA implements UsuarioService {
    private final UsuarioRepository usuarioRepository;

    @Autowired
    public UsuarioServiceJPA(UsuarioRepository usuarioRepository) {
        this.usuarioRepository = usuarioRepository;
    }

    @Override
    public List<Usuario> findAll() {
        return usuarioRepository.findAll();
    }

    @Override
    public Usuario findById(Long id) {
        return usuarioRepository.findById(id)
                .orElseThrow(()->new HandleNotFound("Usuario no encontrado | id: " + id));
    }

    @Override
    public Usuario save(Usuario usuario) {
        return usuarioRepository.save(usuario);

    }

    @Override
    public Usuario update(Long id, Usuario usuario) {
        Usuario usuarioActual= usuarioRepository.findById(id)
                .orElseThrow(()->new HandleNotFound("Usuario no encontrado | id: " + id));

        usuarioActual.setNombre(usuario.getNombre());
        usuarioActual.setCorreo(usuario.getCorreo());
        usuarioActual.setContrasenia(usuario.getContrasenia());
        return usuarioRepository.save(usuarioActual);
    }

    @Override
    public void deleteById(Long id) {
    if(!usuarioRepository.existsById(id)){
            throw new HandleNotFound("Usuario no encontrado | id: " + id);

     }
        usuarioRepository.deleteById(id);
    }

    @Override
    public Usuario findByCorreo(String correo) {
        return usuarioRepository.findByCorreoIgnoreCase(correo)
                .orElseThrow(()->new HandleNotFound("Usuario no encontrado | correo: " + correo));
    }


}
