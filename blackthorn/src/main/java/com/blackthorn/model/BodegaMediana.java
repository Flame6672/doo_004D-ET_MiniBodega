package com.blackthorn.model;

public class BodegaMediana extends UnidadAlmacenaje{
    // Atributos
    private double superficieM2;
    private double alturaMetros;
    private double capacidadMaximaKg;

    // constructor con id
    public BodegaMediana(String id, String estado, double precioBase, double metrosCuadrados, int arrendatario_id, double superficieM2, double alturaMetros, double capacidadMaximaKg) {
        super(id, estado, precioBase, metrosCuadrados, arrendatario_id);
        this.superficieM2 = superficieM2;
        this.alturaMetros = alturaMetros;
        this.capacidadMaximaKg = capacidadMaximaKg;
    }

    // constructor sin id
    public BodegaMediana(String estado, double precioBase, double metrosCuadrados, int arrendatario_id, double superficieM2, double alturaMetros, double capacidadMaximaKg) {
        super(estado, precioBase, metrosCuadrados, arrendatario_id);
        this.superficieM2 = superficieM2;
        this.alturaMetros = alturaMetros;
        this.capacidadMaximaKg = capacidadMaximaKg;
    }

    public double getSuperficieM2() {
        return superficieM2;
    }

    public void setSuperficieM2(double superficieM2) {
        this.superficieM2 = superficieM2;
    }

    public double getAlturaMetros() {
        return alturaMetros;
    }

    public void setAlturaMetros(double alturaMetros) {
        this.alturaMetros = alturaMetros;
    }

    public double getCapacidadMaximaKg() {
        return capacidadMaximaKg;
    }

    public void setCapacidadMaxima(double capacidadMaximaKg) {
        this.capacidadMaximaKg = capacidadMaximaKg;
    }

    @Override
    public double calcularArriendoMensual() {
        return getPrecioBaseMensual() + (superficieM2 * 1000);
    }
}
