/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package es.izquierdofp.heroforge.datos;

import java.sql.*;
import java.util.*;

/**
 *
 * @author BOSS
 */
public class EstadisticasDAO {

    public double pesoTotal(int personajeId) {
        String sql = "SELECT COALESCE(SUM(o.peso * i.cantidad), 0) FROM inventario i "
                + "JOIN objeto o ON o.id = i.objeto_id WHERE i.personaje_id = ?";
        try (Connection conn = DatabaseManager.getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, personajeId);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return rs.getDouble(1);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return 0;
    }

    public int[] atributosTotales(int personajeId) {
        String sql = "SELECT p.fuerza + COALESCE(SUM(o.bonus_fuerza), 0), "
                + "p.agilidad + COALESCE(SUM(o.bonus_agilidad), 0), "
                + "p.inteligencia + COALESCE(SUM(o.bonus_inteligencia), 0) "
                + "FROM personaje p "
                + "LEFT JOIN inventario i ON i.personaje_id = p.id AND i.equipado = 1 "
                + "LEFT JOIN objeto o ON o.id = i.objeto_id "
                + "WHERE p.id = ? GROUP BY p.id";
        try (Connection conn = DatabaseManager.getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, personajeId);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return new int[]{rs.getInt(1), rs.getInt(2), rs.getInt(3)};
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return new int[]{0, 0, 0};
    }

    public Map<String, Integer> objetosPorRareza() {
        Map<String, Integer> mapa = new LinkedHashMap<>();
        String sql = "SELECT r.nombre, COUNT(o.id) FROM rareza r "
                + "LEFT JOIN objeto o ON o.rareza_id = r.id "
                + "GROUP BY r.id ORDER BY r.id";
        try (Connection conn = DatabaseManager.getConnection(); Statement st = conn.createStatement(); ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                mapa.put(rs.getString(1), rs.getInt(2));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return mapa;
    }

}
