package com.blackthorn.controller;

import java.util.ArrayList;

import com.blackthorn.dao.UnidadAlmacenajeDAO;
import com.blackthorn.model.BodegaGrande;
import com.blackthorn.model.BodegaMediana;
import com.blackthorn.model.Casillero;
import com.blackthorn.model.UnidadAlmacenaje;

public class UnidadAlmacenajeController {
    public static final int limite_arriendos_activos = 3;
    private UnidadAlmacenajeDAO unidadDAO;

    public UnidadAlmacenajeController() {
        this.unidadDAO = new UnidadAlmacenajeDAO();
    }

    public ArrayList<UnidadAlmacenaje> obtenerTodos() {
        return unidadDAO.obtenerTodos();
    }

    public int contarArriendosActivos(int clienteId) {
        return unidadDAO.contarArriendoPorCliente(clienteId);
    }

    public boolean guardarCasillero(String id)
}