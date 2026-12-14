package com.blackthorn.model;

public class BodegaGrande extends UnidadAlmacenaje{

    private double superficieM2;
    private double alturaMetros; 
    private double capacidadMaximaKg;
    private boolean accesoVehicular;

    // constructor con id 
    public BodegaGrande(String id, String estado, double precioBase, double metrosCuadrados, int arrendatario_id, double superficieM2, double alturaMetros, double capacidadMaximaKg, boolean accesoVehicular) {
        super(id, estado, precioBase, metrosCuadrados, arrendatario_id);
        this.superficieM2 = superficieM2;
        this.alturaMetros = alturaMetros;
        this.capacidadMaximaKg = capacidadMaximaKg;
        this.accesoVehicular = accesoVehicular;
    }

    // constructor sin id
    public BodegaGrande(String estado, double precioBase, double metrosCuadrados, int arrendatario_id, double superficieM2, double alturaMetros, double capacidadMaximaKg, boolean accesoVehicular) {
        super(estado, precioBase, metrosCuadrados, arrendatario_id);
        this.superficieM2 = superficieM2;
        this.alturaMetros = alturaMetros;
        this.capacidadMaximaKg = capacidadMaximaKg;
        this.accesoVehicular = accesoVehicular;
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

    public void setCapacidadMaximaKg(double capacidadMaximaKg) {
        this.capacidadMaximaKg = capacidadMaximaKg;
    }

    public boolean getAccesoVehicular() {
        return accesoVehicular;
    }

    public void setAccesoVehicular(boolean accesoVehicular) {
        this.accesoVehicular = accesoVehicular;
    }
   
    @Override
    public double calcularArriendoMensual() {
        double extraVehicular = accesoVehicular ? 20000 : 0;
        return getPrecioBaseMensual() + (superficieM2 * 1500) + extraVehicular;
    }
}
