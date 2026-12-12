package com.blackthorn.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Types;

import com.blackthorn.database.ConexionDB;
import com.blackthorn.model.UnidadAlmacenaje;
import com.blackthorn.model.Casillero;
import com.blackthorn.model.BodegaMediana;
import com.blackthorn.model.BodegaGrande;

public class UnidadAlmacenajeDAO {
    public static final int limite_arriendos_activos = 3;

    public int contarArriendoPorCliente(int clienteId) {

    }

    public boolean guardar(UnidadAlmacenaje unidad) {
        try (Connection conn = ConexionDB.obtenerConexion()){
            if ( unidad instanceof Casillero c) {
                String sql = "INSERT INTO CASILLERO (id, estado, precio_base_mensual, metros_cuadrados, arrendatario_id, tipo_seguridad) VALUES (? ? ? ? ? ?)";
                try (PreparedStatement ps = conn.prepareStatement(sql)) {
                    ps.setString(1, c.getId());
                    ps.setString(2, c.getEstado());
                    ps.setDouble(3, c.getPrecioBase());
                    ps.setDouble(4, c.getMetrosCuadrados());
                    if (c.getArrendatario_id() > 0) {
                        ps.setInt(5, c.getArrendatario_id());
                    } else {
                        ps.setNull(5, Types.NUMERIC);
                    }
                    ps.setString(6, c.getTipoSeguridad());
                    return ps.executeUpdate() > 0;
                }
            } else if (unidad instanceof BodegaMediana bm) {
                String sql = "INSERT INTO BODEGA_MEDIANA (id, estado, precio_base_mensual, metros_cuadrados, arrendatario_id, altura_metros, capacidad_maxima_kg VALUES (?, ?, ?, ?, ?, ?, ?)";
                try (PreparedStatement ps = conn.prepareStatement(sql)) {
                    ps.setString(1, bm.getId());
                    ps.setString(2, bm.getEstado());
                    ps.setDouble(3, bm.getPrecioBase());
                    ps.setDouble(4, bm.getMetrosCuadrados());
                    if (bm.getArrendatario_id() > 0) {
                        ps.setInt(5, bm.getArrendatario_id());
                    } else {
                        ps.setNull(5, Types.NUMERIC);
                    }
                    ps.setDouble(6, bm.getAlturaMetros());
                    ps.setDouble(7, bm.getCapacidadMaximaKg());
                    return ps.executeUpdate() > 0;
                }
            } else if (unidad instanceof BodegaGrande bg) {
                String sql = "INSET INTO BODEGA_GRANDE (id, estado, precio_base_mensual, metros_cuadrados, arrendatario_id, altura_metros, capacidad_maxima_kg, acceso_vehicular) VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
                try (PreparedStatement ps = conn.prepareStatement(sql)) {
                    ps.setString(1, bg.getId());
                    ps.setString(2, bg.getEstado());
                    ps.setDouble(3, bg.getPrecioBase());
                    ps.setDouble(4, bg.getMetrosCuadrados());
                    if ( bg.getArrendatario_id() > 0) {
                        ps.setInt(5, bg.getArrendatario_id());
                    } else {
                        ps.setNull(5, Types.NUMERIC);
                    }
                    ps.setDouble(6, bg.getAlturaMetros());
                    ps.setDouble(7, bg.getCapacidadMaximaKg());
                    ps.setBoolean(8, bg.getAccesoVehicular());
                    return ps.executeUpdate() > 0;
                }
            }
            return false;
        } catch (SQLException e) {
            System.out.println("Error" + e.getMessage());
            return false;
        }
    }

    
}
