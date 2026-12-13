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

    @Override
    public double calcularArriendoMensual() {
        double recargoSeguridad = 0;

        if("Medio".equalsIgnoreCase(tipoSeguridad)) {
            recargoSeguridad = 5000;
        }else if("Alto".equalsIgnoreCase(tipoSeguridad)){
            recargoSeguridad = 10000;
        }
        
        return getPrecioBase() + recargoSeguridad;
    }
    
}
