package com.proyecto.videojuegosapi.repository;

import com.proyecto.videojuegosapi.entity.Genero;
import com.proyecto.videojuegosapi.entity.Videojuego;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface VideojuegoRepository extends JpaRepository<Videojuego, Long> {

    // buscar por genero
    List<Videojuego> findByGenero(Genero genero);

    // buscar por titulo que contenga el texto (sin importar mayusculas)
    List<Videojuego> findByTituloContainingIgnoreCase(String titulo);

    // JPQL - rango de precios
    @Query("SELECT v FROM Videojuego v WHERE v.precio BETWEEN :precioMin AND :precioMax")
    List<Videojuego> buscarPorRangoDePrecio(@Param("precioMin") Double precioMin, @Param("precioMax") Double precioMax);

    // SQL nativo - ultimos 5 registrados
    @Query(value = "SELECT * FROM videojuegos ORDER BY fecha_creacion DESC LIMIT 5", nativeQuery = true)
    List<Videojuego> obtenerUltimos5Registrados();
}
