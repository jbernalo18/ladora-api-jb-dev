package com.ladora.ladora.api.controller;

import com.ladora.ladora.api.dto.UsuarioResponse;
import com.ladora.ladora.api.service.UsuarioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("api/ladora/usuarios")
public class UsuarioController {
    private final UsuarioService usuarioService;

    @Autowired
    public UsuarioController(UsuarioService usuarioService) {
        this.usuarioService = usuarioService;
    }

    @GetMapping("/me")
    public UsuarioResponse getMe(Authentication authentication) {
        return UsuarioResponse.fromEntity(usuarioService.findByCorreo(authentication.getName()));
    }
}