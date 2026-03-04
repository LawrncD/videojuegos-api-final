package com.proyecto.videojuegosapi.controller;

import com.proyecto.videojuegosapi.entity.Desarrolladora;
import com.proyecto.videojuegosapi.service.DesarrolladoraService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/desarrolladoras")
public class DesarrolladoraController {

    @Autowired
    private DesarrolladoraService desarrolladoraService;

    @GetMapping
    public ResponseEntity<List<Desarrolladora>> listarTodas() {
        return ResponseEntity.ok(desarrolladoraService.listarTodas());
    }

    @PostMapping
    public ResponseEntity<Desarrolladora> crear(@RequestBody Desarrolladora desarrolladora) {
        Desarrolladora nueva = desarrolladoraService.crear(desarrolladora);
        return ResponseEntity.status(HttpStatus.CREATED).body(nueva);
    }
}
