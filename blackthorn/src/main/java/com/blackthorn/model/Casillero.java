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

    public String getTipoSeguridad() {
        return tipoSeguridad;
    }

    public void setTipoSeguridad(String tipoSeguridad) {
        this.tipoSeguridad = tipoSeguridad;
    }

    private double obtenerRecargoSeguridad() {
        
        if("Medio".equalsIgnoreCase(tipoSeguridad)) {
            return  500;
        } if("Alto".equalsIgnoreCase(tipoSeguridad)){
            return  10000;
        }
        
        return 0;
    }

    @Override
    public double calcularArriendoMensual() {
        return getPrecioBaseMensual() + obtenerRecargoSeguridad();
    }
    
}
