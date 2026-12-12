package com.blackthorn.model;

public class Casillero extends UnidadAlmacenaje{
    // atributos
    private String tipoSeguridad;

    // constructor 
    public Casillero(String id, String estado, double precioBase, double metrosCuadrados, int arrendatario_id, String tipoSeguridad) {
        super(id, estado, precioBase, metrosCuadrados, arrendatario_id);
        this.tipoSeguridad = tipoSeguridad;
    }

    public Casillero(String estado, double precioBase, double metrosCuadrados, int arrendatario_id, String tipoSeguridad) {
        super(estado, precioBase, metrosCuadrados, arrendatario_id);
        this.tipoSeguridad = tipoSeguridad;
    }

    @Override
    public double calcularArriendoMensual() {
        return getPrecioBase() + 
    }

    public String getTipoSeguridad() {
        return tipoSeguridad;
    }

    public void setTipoSeguridad(String tipoSeguridad) {
        this.tipoSeguridad = tipoSeguridad;
    }

    
}