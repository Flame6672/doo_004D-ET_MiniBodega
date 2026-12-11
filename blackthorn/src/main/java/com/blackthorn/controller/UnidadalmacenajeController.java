package com.blackthorn.controller;

public class UnidadAlmacenajeController {
    public estatic final int limite_arriendos_activos = 3;
    
    public String registrarArriendo(Cliente cliente, UnidadAlmacenaje unidad) {
        if (!unidad.esDisponibleParaArrendar()) {
            return "la unidad" + unidad.getId() + " no esta disponible para arrendar";
        }
        
        if (arriendosActivosEnDb >= limite_arriendos_activos) {
            return "Alerta: El cliente " + cliente.getNombre() + cliente.getApellido() + " ya alcanzo el limite maximo permitido de " + limite_arriendos_activos + " unidades arrendadas simultaneamente. Se bloqueo el guardado";
        }
        unidad.setArrendatarioId(cliente.getId());
        unidad.setEstado(UnidadAlmacenaje.estado_arrendado);
        cliente.agregarUnidad(unidad);
        return "Arriendo registrado correctamente para la unidad " + unidad.getId() + " Valor mensual: $" + unidad.calcularArriendoMensual();
    }
}
