package com.proyecto.videojuegosapi.service;

import com.proyecto.videojuegosapi.entity.Genero;
import com.proyecto.videojuegosapi.entity.Videojuego;
import com.proyecto.videojuegosapi.exception.ResourceNotFoundException;
import com.proyecto.videojuegosapi.repository.DesarrolladoraRepository;
import com.proyecto.videojuegosapi.repository.VideojuegoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class VideojuegoService {

    @Autowired
    private VideojuegoRepository videojuegoRepository;

    @Autowired
    private DesarrolladoraRepository desarrolladoraRepository;

    // calcula el IVA (19%) y lo pone en el campo transient
    private Videojuego calcularIva(Videojuego videojuego) {
        if (videojuego.getPrecio() != null) {
            videojuego.setPrecioConIva(Math.round(videojuego.getPrecio() * 1.19 * 100.0) / 100.0);
        }
        return videojuego;
    }

    private List<Videojuego> calcularIvaLista(List<Videojuego> videojuegos) {
        videojuegos.forEach(this::calcularIva);
        return videojuegos;
    }

    // validaciones antes de guardar
    private void validarVideojuego(Videojuego videojuego) {
        if (videojuego.getTitulo() == null || videojuego.getTitulo().trim().isEmpty()) {
            throw new IllegalArgumentException("El título no puede estar vacío");
        }
        if (videojuego.getPrecio() == null || videojuego.getPrecio() < 0) {
            throw new IllegalArgumentException("El precio no puede ser negativo");
        }
        if (videojuego.getDesarrolladora() == null || videojuego.getDesarrolladora().getId() == null) {
            throw new IllegalArgumentException("Debe asignar una desarrolladora válida al videojuego");
        }
        desarrolladoraRepository.findById(videojuego.getDesarrolladora().getId())
                .orElseThrow(() -> new ResourceNotFoundException(
                        "La desarrolladora con ID " + videojuego.getDesarrolladora().getId() + " no existe"));
    }

    public List<Videojuego> listarTodos() {
        return calcularIvaLista(videojuegoRepository.findAll());
    }

    public Videojuego obtenerPorId(Long id) {
        Videojuego videojuego = videojuegoRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Videojuego no encontrado con ID: " + id));
        return calcularIva(videojuego);
    }

    public Videojuego crear(Videojuego videojuego) {
        validarVideojuego(videojuego);
        videojuego.setDesarrolladora(
                desarrolladoraRepository.findById(videojuego.getDesarrolladora().getId()).get()
        );
        Videojuego guardado = videojuegoRepository.save(videojuego);
        return calcularIva(guardado);
    }

    public Videojuego actualizar(Long id, Videojuego videojuegoActualizado) {
        Videojuego existente = videojuegoRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Videojuego no encontrado con ID: " + id));

        validarVideojuego(videojuegoActualizado);

        existente.setTitulo(videojuegoActualizado.getTitulo());
        existente.setPrecio(videojuegoActualizado.getPrecio());
        existente.setCodigoRegistro(videojuegoActualizado.getCodigoRegistro());
        existente.setGenero(videojuegoActualizado.getGenero());
        existente.setDesarrolladora(
                desarrolladoraRepository.findById(videojuegoActualizado.getDesarrolladora().getId()).get()
        );

        Videojuego guardado = videojuegoRepository.save(existente);
        return calcularIva(guardado);
    }

    public void eliminar(Long id) {
        Videojuego videojuego = videojuegoRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Videojuego no encontrado con ID: " + id));
        videojuegoRepository.delete(videojuego);
    }

    public List<Videojuego> buscarPorGenero(Genero genero) {
        return calcularIvaLista(videojuegoRepository.findByGenero(genero));
    }

    public List<Videojuego> buscarPorTitulo(String titulo) {
        return calcularIvaLista(videojuegoRepository.findByTituloContainingIgnoreCase(titulo));
    }

    public List<Videojuego> buscarPorRangoDePrecio(Double min, Double max) {
        return calcularIvaLista(videojuegoRepository.buscarPorRangoDePrecio(min, max));
    }

    public List<Videojuego> obtenerUltimos5() {
        return calcularIvaLista(videojuegoRepository.obtenerUltimos5Registrados());
    }

    // aplica un % de descuento al precio y lo guarda
    public Videojuego aplicarDescuento(Long id, Double porcentaje) {
        if (porcentaje == null || porcentaje < 0 || porcentaje > 100) {
            throw new IllegalArgumentException("El porcentaje de descuento debe estar entre 0 y 100");
        }

        Videojuego videojuego = videojuegoRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Videojuego no encontrado con ID: " + id));

        Double nuevoPrecio = Math.round(videojuego.getPrecio() * (1 - porcentaje / 100) * 100.0) / 100.0;
        videojuego.setPrecio(nuevoPrecio);

        Videojuego guardado = videojuegoRepository.save(videojuego);
        return calcularIva(guardado);
    }
}
