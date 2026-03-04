package com.proyecto.videojuegosapi.controller;

import com.proyecto.videojuegosapi.entity.Videojuego;
import com.proyecto.videojuegosapi.service.VideojuegoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/videojuegos")
public class VideojuegoController {

    @Autowired
    private VideojuegoService videojuegoService;

    @GetMapping
    public ResponseEntity<List<Videojuego>> listarTodos() {
        return ResponseEntity.ok(videojuegoService.listarTodos());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Videojuego> obtenerPorId(@PathVariable Long id) {
        return ResponseEntity.ok(videojuegoService.obtenerPorId(id));
    }

    @PostMapping
    public ResponseEntity<Videojuego> crear(@RequestBody Videojuego videojuego) {
        Videojuego nuevo = videojuegoService.crear(videojuego);
        return ResponseEntity.status(HttpStatus.CREATED).body(nuevo);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Videojuego> actualizar(@PathVariable Long id, @RequestBody Videojuego videojuego) {
        return ResponseEntity.ok(videojuegoService.actualizar(id, videojuego));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        videojuegoService.eliminar(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/buscar")
    public ResponseEntity<List<Videojuego>> buscarPorTitulo(@RequestParam String titulo) {
        return ResponseEntity.ok(videojuegoService.buscarPorTitulo(titulo));
    }

    @GetMapping("/rango-precio")
    public ResponseEntity<List<Videojuego>> buscarPorRangoPrecio(
            @RequestParam Double min,
            @RequestParam Double max) {
        return ResponseEntity.ok(videojuegoService.buscarPorRangoDePrecio(min, max));
    }

    @PatchMapping("/{id}/descuento")
    public ResponseEntity<Videojuego> aplicarDescuento(
            @PathVariable Long id,
            @RequestParam Double porcentaje) {
        return ResponseEntity.ok(videojuegoService.aplicarDescuento(id, porcentaje));
    }
}
