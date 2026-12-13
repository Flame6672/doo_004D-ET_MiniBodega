package com.blackthorn.model;

// Interfaz en DOO: define  el contrato comun de las unidades arrendables 
public interface Arrendable {
    // Metodos obligatorios que deben implementar las unidades de almacenaje
    double calcularArriendoMensual();
    boolean cambiarEstado(String nuevoEstado);
    boolean validarFormatoCodigo(String codigo);
}
