package com.proyecto.videojuegosapi.service;

import com.proyecto.videojuegosapi.entity.Desarrolladora;
import com.proyecto.videojuegosapi.exception.ResourceNotFoundException;
import com.proyecto.videojuegosapi.repository.DesarrolladoraRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DesarrolladoraService {

    @Autowired
    private DesarrolladoraRepository desarrolladoraRepository;

    public List<Desarrolladora> listarTodas() {
        return desarrolladoraRepository.findAll();
    }

    public Desarrolladora obtenerPorId(Long id) {
        return desarrolladoraRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Desarrolladora no encontrada con ID: " + id));
    }

    public Desarrolladora crear(Desarrolladora desarrolladora) {
        return desarrolladoraRepository.save(desarrolladora);
    }
}
