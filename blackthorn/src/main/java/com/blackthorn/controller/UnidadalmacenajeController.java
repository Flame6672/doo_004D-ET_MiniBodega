package com.blackthorn.controller;

public class UnidadAlmacenajeController {
    public estatic final int limite_arriendos_activos = 3;
    
    public String registrarArriendo(Cliente cliente, UnidadAlmacenaje unidad) {
        if (!unidad.esDisponibleParaArrendar()) {
            return "la unidad" + unidad.getId() + " no esta disponible para arrendar";
        }
        
    }
}
