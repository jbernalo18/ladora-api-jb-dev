package com.ladora.ladora.api.repository;

import com.ladora.ladora.api.model.Proyecto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProyectoRepository extends JpaRepository<Proyecto,Long> {
    List<Proyecto> findByNombreContaining(String nombre);
    List<Proyecto> findByUsuario_Correo(String correo);


}
