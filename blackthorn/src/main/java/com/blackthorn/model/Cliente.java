package com.blackthorn.model;

import java.util.ArrayList;
import java.util.List;

// Entidad relaciona a DOO (1 a Muschos): un cliente puede tener varias unidades de almacenaje 
public class Cliente {
    private String rut;
    private String nombre;
    private String apellido;
    private String telefono;
    private String correoElectronico;
    private List<UnidadAlmacenaje> unidades;

    public Cliente(String rut, String nombre, String apellido, String telefono, String correoElectronico) {
        this.rut = rut;
        this.nombre = nombre;
        this.apellido = apellido;   
        this.telefono = telefono;     
        this.correoElectronico = correoElectronico;
        this.unidades = new ArrayList<>();
    }

    // Regals de negocio: cuenta cuantas unnidades del cliente estan en estado "Arriendo"
    public int contarArriendosActivos() {
        int activos = 0;
        for(UnidadAlmacenaje unidad : unidades) {
            if("Arrendado".equalsIgnoreCase(unidad.getEstado())){
                activos++;
            }
        }
        return activos;
    }

    // Regla de negocio; maximo 3 arriendos activos  simultanneamente por cliente
    public boolean puedeArrendarNuevaUnidad() {
        return contarArriendosActivos() < 3;
    }

    public boolean asignarUnidad(UnidadAlmacenaje unidad) {
        if(unidad == null) {
            return false;
        }
        if("Arrendado".equalsIgnoreCase(unidad.getEstado()) && !puedeArrendarNuevaUnidad()) {
            return false;
        }
        unidades.add(unidad);
        return true;
    }

    public String getRut() {
        return rut;
    }

    public void setRut(String rut) {
        this.rut = rut;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public void setApellido(String apellido) {
        this.apellido = apellido;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public String getCorreoElectronico() {
        return correoElectronico;
    }

    public void setCorreoElectronico(String correoElectronico) {
        this.correoElectronico = correoElectronico;
    }

    public List<UnidadAlmacenaje> getUnidades() {
        return unidades;
    }

    public void setUnidades(List<UnidadAlmacenaje> unidades) {
        this.unidades = unidades;
    }
}