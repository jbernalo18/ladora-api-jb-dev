package com.ladora.ladora.api.repository;

import com.ladora.ladora.api.model.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UsuarioRepository extends JpaRepository<Usuario,Long> {
    Usuario findByCorreo(String correo);
}
