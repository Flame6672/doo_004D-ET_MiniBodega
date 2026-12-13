package com.blackthorn.dao;

import java.util.List;

import com.blackthorn.model.UnidadAlmacenaje;

public interface UnidadAlmacenajeDAO {
    boolean guardar(UnidadAlmacenaje unidad);
    List<UnidadAlmacenaje> obtenerTodos();
    boolean actualizar(UnidadAlmacenaje unidad);
    boolean eliminar(String id, String tipo);
    int contarArriendoPorCliente(int clienteId);
}
