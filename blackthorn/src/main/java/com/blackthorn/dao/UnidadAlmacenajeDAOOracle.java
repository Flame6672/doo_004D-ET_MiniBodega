package com.blackthorn.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Types;
import java.util.ArrayList;
import java.sql.ResultSet;

import com.blackthorn.database.ConexionDB;
import com.blackthorn.model.UnidadAlmacenaje;
import com.blackthorn.model.Casillero;
import com.blackthorn.model.BodegaMediana;
import com.blackthorn.model.BodegaGrande;

public class UnidadAlmacenajeDAOOracle implements UnidadAlmacenajeDAO {

    @Override
    public int contarArriendoPorCliente(int clienteId) {
        int total = 0;

        String sqlCasillero = "SELECT COUNT(*) FROM CASILLERO WHERE arrendatario_id = ? AND estado = 'Arrendado'";
        String sqlMediana = "SELECT COUNT(*) FROM BODEGA_MEDIANA WHERE arrendatario_id = ? AND estado = 'Arrendado'";
        String sqlGrande = "SELECT COUNT(*) FROM BODEGA_GRANDE WHERE arrendatario_id = ? AND estado = 'Arrendado'";

        try (Connection conn = ConexionDB.obtenerConexion()) {
            try (PreparedStatement ps = conn.prepareStatement(sqlCasillero)) {
                ps.setInt(1, clienteId);
                try (ResultSet rs = ps.executeQuery()){
                    if (rs.next()) {
                        total += rs.getInt(1);
                    }
                }
            }

            try (PreparedStatement ps = conn.prepareStatement(sqlMediana)) {
                ps.setInt(1, clienteId);
                try (ResultSet rs = ps.executeQuery()) {
                    if (rs.next()){
                        total += rs.getInt(1);
                    }
                }
            }

            try (PreparedStatement ps = conn.prepareStatement(sqlGrande)) {
                ps.setInt(1, clienteId);
                    try (ResultSet rs = ps.executeQuery()) {
                        if (rs.next()) {
                            total += rs.getInt(1);
                        }
                }
            }
        } catch (SQLException e) {
            System.out.println("Error" + e.getMessage());
        }
        return total;
    }

    @Override
    public boolean guardar(UnidadAlmacenaje unidad) {
        try (Connection conn = ConexionDB.obtenerConexion()){
            if ( unidad instanceof Casillero c) {
                String sql = "INSERT INTO CASILLERO (id, estado, precio_base_mensual, metros_cuadrados, arrendatario_id, tipo_seguridad) VALUES (?, ?, ?, ?, ?, ?)";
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
                String sql = "INSERT INTO BODEGA_MEDIANA (id, estado, precio_base_mensual, metros_cuadrados, arrendatario_id, altura_metros, capacidad_maxima_kg) VALUES (?, ?, ?, ?, ?, ?, ?)";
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
                String sql = "INSERT INTO BODEGA_GRANDE (id, estado, precio_base_mensual, metros_cuadrados, arrendatario_id, altura_metros, capacidad_maxima_kg, acceso_vehicular) VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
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


    public ArrayList<UnidadAlmacenaje> obtenerTodos() {
        ArrayList<UnidadAlmacenaje> lista = new ArrayList<>();
        try (Connection conn = ConexionDB.obtenerConexion()) {
            String sqlCasillero = "SELECT id, estado, precio_base_mensual, metros_cuadrados, arrendatario_id, tipo_seguridad FROM CASILLERO ORDER BY id ASC";
            try (PreparedStatement ps = conn.prepareStatement(sqlCasillero); ResultSet rs = ps.executeQuery()){

                while (rs.next()) {
                    lista.add(new Casillero(
                        rs.getString("id"),
                        rs.getString("estado"),
                        rs.getDouble("precio_base_mensual"),
                        rs.getDouble("metros_cuadrados"),
                        rs.getInt("arrendatario_id"),
                        rs.getString("tipo_seguridad")
                    ));
                }
            }

            String sqlMediana = "SELECT id, estado, precio_base_mensual, metros_cuadrados, arrendatario_id, altura_metros, capacidad_maxima_kg FROM BODEGA_MEDIANA ORDER BY id ASC";
            try (PreparedStatement ps = conn.prepareStatement(sqlMediana); ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    double metros = rs.getDouble("metros_cuadrados");
                    lista.add(new BodegaMediana(
                        rs.getString("id"),
                        rs.getString("estado"),
                        rs.getDouble("precio_base_mensual"),
                        metros,
                        rs.getInt("arrendatario_id"),
                        metros,
                        rs.getDouble("altura_metros"),
                        rs.getDouble("capacidad_maxima_kg")
                    ));
                }
            }

            String sqlGrande = "SELECT id, estado, precio_base_mensual, metros_cuadrados, arrendatario_id, altura_metros, capacidad_maxima_kg, acceso_vehicular FROM BODEGA_GRANDE ORDER BY id ASC";
            try (PreparedStatement ps = conn.prepareStatement(sqlGrande); ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    double metros = rs.getDouble("metros_cuadrados");
                    lista.add(new BodegaGrande(
                        rs.getString("id"),
                        rs.getString("estado"),
                        rs.getDouble("precio_base_mensual"),
                        metros,
                        rs.getInt("arrendatario_id"),
                        metros,
                        rs.getDouble("altura_metros"),
                        rs.getDouble("capacidad_maxima_kg"),
                        rs.getInt("acceso_vehicular") == 1
                    ));
                }
            }
        } catch (SQLException e) {
            System.out.println("Error al leer unidades: " + e.getMessage());
        }
        return lista;
    }

    @Override
    public boolean actualizar(UnidadAlmacenaje unidad) {
        try (Connection conn = ConexionDB.obtenerConexion()) {
            if (unidad instanceof Casillero c) {
                String sql = "UPDATE CASILLERO SET estado = ?, precio_base_mensual = ?, metros_cuadrados = ?, arrendatario_id = ?, tipo_seguridad = ? WHERE id = ?";
                try (PreparedStatement ps = conn.prepareStatement(sql)) {
                    ps.setString(1, c.getEstado());
                    ps.setDouble(2, c.getPrecioBase());
                    ps.setDouble(3, c.getMetrosCuadrados());
                    if (c.getArrendatario_id() > 0) {
                        ps.setInt(4, c.getArrendatario_id());
                    } else {
                        ps.setNull(4, Types.NUMERIC);
                    }
                    ps.setString(5, c.getTipoSeguridad());
                    ps.setString(6, c.getId());
                    return ps.executeUpdate() > 0;
                }
            } else if (unidad instanceof BodegaMediana bm) {
                String sql = "UPDATE BODEGA_MEDIANA SET estado = ?, precio_base_mensual = ?, metros_cuadrados = ?, arrendatario_id = ?, altura_metros = ?, capacidad_maxima_kg = ? WHERE id = ?";
                try (PreparedStatement ps = conn.prepareStatement(sql)) {
                    ps.setString(1, bm.getEstado());
                    ps.setDouble(2, bm.getPrecioBase());
                    ps.setDouble(3, bm.getMetrosCuadrados());
                    if (bm.getArrendatario_id() > 0) {
                        ps.setInt(4, bm.getArrendatario_id());
                    } else {
                        ps.setNull(4, Types.NUMERIC);
                    }
                    ps.setDouble(5, bm.getAlturaMetros());
                    ps.setDouble(6, bm.getCapacidadMaximaKg());
                    ps.setString(7, bm.getId());
                    return ps.executeUpdate() > 0;
                }
            } else if (unidad instanceof BodegaGrande bg) {
                String sql = "UPDATE BODEGA_GRANDE SET estado = ?, precio_base_mensual = ?, metros_cuadrados = ?, arrendatario_id = ?, altura_metros = ?, capacidad_maxima_kg = ?, acceso_vehicular = ? WHERE id = ?";
                try (PreparedStatement ps = conn.prepareStatement(sql)) {
                    ps.setString(1, bg.getEstado());
                    ps.setDouble(2, bg.getPrecioBase());
                    ps.setDouble(3, bg.getMetrosCuadrados());
                    if (bg.getArrendatario_id() > 0) {
                        ps.setInt(4, bg.getArrendatario_id());
                    } else {
                        ps.setNull(4, Types.NUMERIC);
                    }
                    ps.setDouble(5, bg.getAlturaMetros());
                    ps.setDouble(6, bg.getCapacidadMaximaKg());
                    ps.setBoolean(7, bg.getAccesoVehicular());
                    ps.setString(8, bg.getId());                    
                    return ps.executeUpdate() > 0;
                }
            }
            return false;
        } catch (SQLException e) {
            System.out.println("Error" + e.getMessage());
            return false;
        }
    }

    @Override
    public boolean eliminar(String id, String tipo) {
        String tabla = switch (tipo) {
            case "Casillero" -> "CASILLERO";
            case "BodegaMediana" -> "BODEGA_MEDIANA";
            case "BodegaGrande" -> "BODEGA_GRANDE";
            default -> null;
        };
        if (tabla == null) {
            return false;
        }
        String sql = "DELETE FROM " + tabla + " WHERE id = ?";
        try (Connection conn = ConexionDB.obtenerConexion(); PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, id);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Error" + e.getMessage());
            return false;
        }
    }
    
}
