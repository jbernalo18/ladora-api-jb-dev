package com.ladora.ladora.api.controller;

import com.ladora.ladora.api.dto.TareaRequest;
import com.ladora.ladora.api.dto.TareaResponse;
import com.ladora.ladora.api.model.Tarea;
import com.ladora.ladora.api.service.TareaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("api/ladora/tareas")
public class TareaController {
    private final TareaService tareaService;

    @Autowired
    public TareaController(TareaService tareaService) {
        this.tareaService = tareaService;
    }

    @GetMapping
    public List<TareaResponse> getAllTasks() {
        return tareaService.findAll()
                .stream()
                .map(TareaResponse::fromEntity)
                .collect(Collectors.toList());
    }

    @GetMapping("/{id}")
    public TareaResponse getTaskById(@PathVariable Long id) {
        return TareaResponse.fromEntity(tareaService.findById(id));
    }

    @PostMapping
    public ResponseEntity<TareaResponse> save(@RequestBody TareaRequest tareaRequest) {
        Tarea guardada = tareaService.save(tareaRequest.toEntity(), tareaRequest.getProyectoId());
        return ResponseEntity.status(HttpStatus.CREATED).body(TareaResponse.fromEntity(guardada));
    }

    @PutMapping("/{id}")
    public ResponseEntity<TareaResponse> update(@PathVariable Long id, @RequestBody TareaRequest tareaRequest) {
        Tarea actualizada = tareaService.update(id, tareaRequest.toEntity());
        return ResponseEntity.ok(TareaResponse.fromEntity(actualizada));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteById(@PathVariable Long id) {
        tareaService.deleteById(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/buscar")
    public ResponseEntity<List<TareaResponse>> findByNombre(@RequestParam String nombre) {
        List<TareaResponse> respuesta = tareaService.findByNombre(nombre)
                .stream()
                .map(TareaResponse::fromEntity)
                .collect(Collectors.toList());
        return ResponseEntity.ok(respuesta);
    }
}