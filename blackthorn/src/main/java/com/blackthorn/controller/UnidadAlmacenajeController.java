package com.blackthorn.controller;

import java.util.List;

import com.blackthorn.model.UnidadAlmacenaje;
import com.blackthorn.repository.UnidadAlmacenajeRepository;

public class UnidadAlmacenajeController {
    private UnidadAlmacenajeRepository repository;

    public UnidadAlmacenajeController() {
        this.repository = new UnidadAlmacenajeRepository();
    }

    public List<UnidadAlmacenaje> obtenerUnidades() {
        return repository.listarUnidades();
    }

    public boolean guardarUnidad(UnidadAlmacenaje unidad) {
        if (unidad == null || unidad.getId() == null || unidad.getId().isBlank()) {
            return false;
        }
        return repository.registrarUnidad(unidad);
    }

    public boolean arrendar(UnidadAlmacenaje unidad, int clienteId) {
        if (unidad == null || clienteId <= 0) {
            return false;
        }
        return repository.arrendarUnidad(unidad, clienteId);
    }

    public boolean cambiarSiguienteEstado(UnidadAlmacenaje unidad) {
        if (unidad == null) {
            return false;
        }
        return repository.avanzarEstado(unidad);
    }

    public boolean eliminar(String id, String tipo) {
        if (id == null || id.isBlank() || tipo == null || tipo.isBlank()) {
            return false;
        }
        return repository.eliminarUnidad(id.trim(), tipo.trim());
    }
}