package com.blackthorn.repository;

import java.util.List;

import com.blackthorn.dao.UnidadAlmacenajeDAO;
import com.blackthorn.dao.UnidadAlmacenajeDAOOracle;
import com.blackthorn.model.UnidadAlmacenaje;

public class UnidadAlmacenajeRepository {
    public static int max_arriendo_activos = 3;
    private UnidadAlmacenajeDAO unidadDAO;

    public UnidadAlmacenajeRepository() {
        this.unidadDAO = new UnidadAlmacenajeDAOOracle();
    }

    public List<UnidadAlmacenaje> listarUnidades() {
        return unidadDAO.obtenerTodos();
    }

    public boolean registrarUnidad(UnidadAlmacenaje unidad) {
        if ("Arrendado".equals(unidad.getEstado()) && unidad.getArrendatario_id() > 0) {
            int activos = unidadDAO.contarArriendoPorCliente(unidad.getArrendatario_id());
            if (activos >= max_arriendo_activos) {
                return false;
            }
        }
        return unidadDAO.guardar(unidad);
    }

    public boolean arrendarUnidad(UnidadAlmacenaje unidad, int clienteId) {
        if (!"Disponible".equals(unidad.getEstado())) {
            return false;
        }
        int activos = unidadDAO.contarArriendoPorCliente(clienteId);
        if (activos >= max_arriendo_activos) {
            return false;
        }
        unidad.setEstado("Arrendado");
        unidad.setArrendatario_id(clienteId);
        return unidadDAO.actualizar(unidad);
    }

    public boolean avanzarEstado(UnidadAlmacenaje unidad) {
        String actual = unidad.getEstado();
        String siguiente = null;

        if ("Arrendado".equals(actual)) {
            siguiente = "En Mantenimiento";
            unidad.setArrendatario_id(0);
        } else if ("En mantenimiento".equals(actual)) {
            siguiente = "Disponible";
            unidad.setArrendatario_id(0);
        }

        if (siguiente == null) {
            return false;
        }
        unidad.setEstado(siguiente);
        return unidadDAO.actualizar(unidad);
    }

    public boolean eliminarUnidad(String id, String tipo) {
        return unidadDAO.eliminar(id, tipo);
    }
}
