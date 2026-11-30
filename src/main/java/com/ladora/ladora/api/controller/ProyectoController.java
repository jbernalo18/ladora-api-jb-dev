package com.ladora.ladora.api.controller;

import com.ladora.ladora.api.dto.ProyectoRequest;
import com.ladora.ladora.api.dto.ProyectoResponse;
import com.ladora.ladora.api.model.Proyecto;
import com.ladora.ladora.api.service.ProyectoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("api/ladora/proyectos")
public class ProyectoController {
    private final ProyectoService proyectoService;

    @Autowired
    public ProyectoController(ProyectoService proyectoService) {
        this.proyectoService = proyectoService;
    }

    @GetMapping
    public List<ProyectoResponse> getAllProjects(Authentication authentication) {
        return proyectoService.findByUsuario(authentication.getName())
                .stream()
                .map(ProyectoResponse::fromEntity)
                .collect(Collectors.toList());
    }

    @GetMapping("/{id}")
    public ProyectoResponse getProjectById(@PathVariable Long id) {
        return ProyectoResponse.fromEntity(proyectoService.findById(id));
    }

    @PostMapping
    public ResponseEntity<ProyectoResponse> save(@RequestBody ProyectoRequest proyectoRequest, Authentication authentication) {
        Proyecto proyecto = proyectoRequest.toEntity();
        Proyecto guardado = proyectoService.save(proyecto, authentication.getName());
        return ResponseEntity.status(HttpStatus.CREATED).body(ProyectoResponse.fromEntity(guardado));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ProyectoResponse> update(@PathVariable Long id, @RequestBody ProyectoRequest proyectoRequest) {
        Proyecto actualizado = proyectoService.update(id, proyectoRequest.toEntity());
        return ResponseEntity.ok(ProyectoResponse.fromEntity(actualizado));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteById(@PathVariable Long id) {
        proyectoService.deleteById(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/buscar")
    public ResponseEntity<List<ProyectoResponse>> findByNombre(@RequestParam String nombre) {
        List<ProyectoResponse> proyectoResponse = proyectoService.findByNombre(nombre)
                .stream()
                .map(ProyectoResponse::fromEntity)
                .collect(Collectors.toList());
        return ResponseEntity.ok(proyectoResponse);
    }
}