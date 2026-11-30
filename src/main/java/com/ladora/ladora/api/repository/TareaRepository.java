package com.ladora.ladora.api.repository;

import com.ladora.ladora.api.model.Tarea;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface TareaRepository extends JpaRepository<Tarea, Long> {
    List<Tarea> findByNombreContaining(String nombre);

}
