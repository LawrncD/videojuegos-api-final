package com.proyecto.videojuegosapi.repository;

import com.proyecto.videojuegosapi.entity.Desarrolladora;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface DesarrolladoraRepository extends JpaRepository<Desarrolladora, Long> {
}
