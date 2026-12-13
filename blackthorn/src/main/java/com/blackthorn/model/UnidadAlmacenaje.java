package com.blackthorn.model;

public abstract class UnidadAlmacenaje implements Arrendable{
    // atributos propios
    private String id;
    private String estado;
    private double precioBaseMensual;
    private double metrosCuadrados;
    private int arrendatario_id;

    // Contructor 1: con id (DAO al hacer select)
    public UnidadAlmacenaje(String id, String estado, double precioBase, double metrosCuadrados, int arrendatario_id) {
        this.id = id;
        this.estado = estado;
        this.precioBaseMensual = precioBase;
        this.metrosCuadrados = metrosCuadrados;
        this.arrendatario_id = arrendatario_id;
    }

    // Constructor 2 Sin id
    public UnidadAlmacenaje(String estado, double precioBase, double metrosCuadrados, int arrendatario_id) {
        this.estado = estado;
        this.precioBaseMensual = precioBase;
        this.metrosCuadrados = metrosCuadrados;
        this.arrendatario_id = arrendatario_id;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public double getPrecioBaseMensual() {
        return precioBaseMensual;
    }

    public void setPrecioBaseMensual(double precioBase) {
        this.precioBaseMensual = precioBase;
    }

    public double getMetrosCuadrados() {
        return metrosCuadrados;
    }

    public void setMetrosCuadrados(double metrosCuadrados) {
        this.metrosCuadrados = metrosCuadrados;
    }

    public int getArrendatario_id() {
        return arrendatario_id;
    }

    public void setArrendatario_id(int arrendatario_id) {
        this.arrendatario_id = arrendatario_id;
    }

    @Override
    public boolean validarFormatoCodigo(String codigo) {
        return codigo != null && codigo.matches("BT-\\d{3}");
    } 

    // Flujo ordenado: Disponible -> Arrendado -> en Mantenimiento -> disponible
    @Override
    public boolean cambiarEstado(String nuevoEstado) {
        if(nuevoEstado == null || this.estado == null) {
            return false;
        }
        if("Disponible".equalsIgnoreCase(this.estado) && "Arrendado".equalsIgnoreCase(nuevoEstado)) {
            this.estado = "Arrendado";
            return true;
        }
        if("Arrendado".equalsIgnoreCase(this.estado) && "Disponible".equalsIgnoreCase(nuevoEstado)) {
            this.estado = "En Mantenimiento";
            return true;
        }
        if("En Mantenimiento".equalsIgnoreCase(this.estado) && "Disponible".equalsIgnoreCase(nuevoEstado)) {
            this.estado = "Disponible";
            return true;
        }
        return false;
    }


    // Metodo abstracto para calcular precio final
    public abstract double calcularArriendoMensual();
    
}
