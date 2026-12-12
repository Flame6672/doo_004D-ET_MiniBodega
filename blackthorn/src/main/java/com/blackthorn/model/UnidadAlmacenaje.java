package com.blackthorn.model;

public abstract class UnidadAlmacenaje {
    // atributos propios
    private String id;
    private String estado;
    private double precioBase;
    private double metrosCuadrados;
    private int arrendatario_id;

    // Contructor 1: con id (DAO al hacer select)
    public UnidadAlmacenaje(String id, String estado, double precioBase, double metrosCuadrados, int arrendatario_id) {
        this.id = id;
        this.estado = estado;
        this.precioBase = precioBase;
        this.metrosCuadrados = metrosCuadrados;
        this.arrendatario_id = arrendatario_id;
    }

    // Constructor 2 Sin id
    public UnidadAlmacenaje(String estado, double precioBase, double metrosCuadrados, int arrendatario_id) {
        this.estado = estado;
        this.precioBase = precioBase;
        this.metrosCuadrados = metrosCuadrados;
        this.arrendatario_id = arrendatario_id;
    }

    public abstract double calcularArriendoMensual();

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

    public double getPrecioBase() {
        return precioBase;
    }

    public void setPrecioBase(double precioBase) {
        this.precioBase = precioBase;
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
    // construccion para hacer el polimorfismo
    //public abstract double calcularCostoFinal();
}