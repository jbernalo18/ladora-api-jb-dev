package com.ladora.ladora.api.controller;

import com.ladora.ladora.api.dto.UsuarioRequest;
import com.ladora.ladora.api.dto.UsuarioResponse;
import com.ladora.ladora.api.model.Usuario;
import com.ladora.ladora.api.service.UsuarioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("api/ladora/usuarios")
public class UsuarioController {
    private final UsuarioService usuarioService;

    @Autowired
    public UsuarioController(UsuarioService usuarioService) {
        this.usuarioService = usuarioService;
    }

    @GetMapping
    public List<UsuarioResponse> getAllUsers() {
        return usuarioService.findAll()
                .stream()
                .map(UsuarioResponse::fromEntity)
                .collect(Collectors.toList());
    }

    @GetMapping("/{id}")
    public UsuarioResponse getUserById(@PathVariable Long id) {
        return UsuarioResponse.fromEntity(usuarioService.findById(id));
    }

    @PostMapping
    public ResponseEntity<UsuarioResponse> save(@RequestBody UsuarioRequest usuarioRequest) {
        Usuario guardado = usuarioService.save(usuarioRequest.toEntity());
        return ResponseEntity.status(HttpStatus.CREATED).body(UsuarioResponse.fromEntity(guardado));
    }

    @PutMapping("/{id}")
    public ResponseEntity<UsuarioResponse> update(@PathVariable Long id, @RequestBody UsuarioRequest usuarioRequest) {
        Usuario actualizado = usuarioService.update(id, usuarioRequest.toEntity());
        return ResponseEntity.ok(UsuarioResponse.fromEntity(actualizado));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteById(@PathVariable Long id) {
        usuarioService.deleteById(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/buscar")
    public ResponseEntity<UsuarioResponse> findByCorreo(@RequestParam String correo) {
        return ResponseEntity.ok(UsuarioResponse.fromEntity(usuarioService.findByCorreo(correo)));
    }
}