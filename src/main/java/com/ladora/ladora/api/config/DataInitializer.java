package com.ladora.ladora.api.config;

import com.ladora.ladora.api.model.Usuario;
import com.ladora.ladora.api.repository.UsuarioRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;
import org.springframework.boot.CommandLineRunner;

@Component
public class DataInitializer implements CommandLineRunner {
    private final UsuarioRepository usuarioRepository;
    private final PasswordEncoder passwordEncoder;

    public DataInitializer(UsuarioRepository usuarioRepository, PasswordEncoder passwordEncoder) {
        this.usuarioRepository = usuarioRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public void run(String... args) throws Exception {
        usuarioRepository.findByCorreoIgnoreCase("juliana@ladora.com")
                .ifPresent(usuario -> {
                    String contrasenia = usuario.getContrasenia();

                    if (!contrasenia.startsWith("$2a$") &&
                            !contrasenia.startsWith("$2b$") &&
                            !contrasenia.startsWith("$2y$")) {
                        usuario.setContrasenia(passwordEncoder.encode(contrasenia));
                        usuarioRepository.save(usuario);
                        System.out.println("Contraseña de usuario actualizada correctamente.");
                    }else{
                        System.out.println("La contraseña ya está encriptada.");
                    }
                });
    }
}