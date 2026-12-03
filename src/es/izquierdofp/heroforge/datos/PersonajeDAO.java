/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package es.izquierdofp.heroforge.datos;

import es.izquierdofp.heroforge.modelo.Personaje;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author victo
 */
public class PersonajeDAO {

    public List<Personaje> listar() {
        List<Personaje> lista = new ArrayList<>();
        try (Connection conn = DatabaseManager.getConnection(); Statement st = conn.createStatement(); ResultSet rs = st.executeQuery("SELECT id, nombre, clase_id, nivel, fuerza, agilidad, inteligencia, avatar from personaje order by nombre")) {
            while (rs.next()) {
                lista.add(mapear(rs));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return lista;
    }

    public List<Personaje> buscar(String texto) {
        List<Personaje> lista = new ArrayList<>();
        for (Personaje p : listar()) {
            if (p.getNombre().toLowerCase().contains(texto.toLowerCase())) {
                lista.add(p);
            }
        }
        return lista;
    }

    public Personaje obtener(int id) {
        Personaje p = null;
        try (Connection conn = DatabaseManager.getConnection(); PreparedStatement ps = conn.prepareStatement("SELECT id, nombre, clase_id, nivel, fuerza, agilidad, inteligencia, avatar FROM personaje where id = ?")) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    p = mapear(rs);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return p;
    }

    public int insertar(Personaje p) {
        try (Connection conn = DatabaseManager.getConnection(); PreparedStatement ps = conn.prepareStatement("INSERT INTO personaje (nombre, clase_id, nivel, fuerza, agilidad, inteligencia, avatar) values (?, ?, ?, ?, ?, ?, ?)",
                Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, p.getNombre());
            ps.setInt(2, p.getClaseId());
            ps.setInt(3, p.getNivel());
            ps.setInt(4, p.getFuerza());
            ps.setInt(5, p.getAgilidad());
            ps.setInt(6, p.getInteligencia());
            ps.setString(7, p.getAvatar());
            ps.executeUpdate();
            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) {
                    int id = rs.getInt(1);
                    p.setId(id);
                    return id;
                }
            }
        } catch (SQLException e) {
            return -1;
        }
        return -1;
    }

    public boolean actualizar(Personaje p) {
        try (Connection conn = DatabaseManager.getConnection(); PreparedStatement ps = conn.prepareStatement("UPDATE personaje SET nombre = ?, clase_id = ?, nivel = ?, fuerza = ?, agilidad = ?, inteligencia = ?, avatar = ? where id = ?")) {
            ps.setString(1, p.getNombre());
            ps.setInt(2, p.getClaseId());
            ps.setInt(3, p.getNivel());
            ps.setInt(4, p.getFuerza());
            ps.setInt(5, p.getAgilidad());
            ps.setInt(6, p.getInteligencia());
            ps.setString(7, p.getAvatar());
            ps.setInt(8, p.getId());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            return false;
        }
    }

    public boolean eliminar(int id) {
        try (Connection conn = DatabaseManager.getConnection(); PreparedStatement ps = conn.prepareStatement("DELETE FROM personaje where id = ?")) {
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            return false;
        }
    }

    public int contar() {
        try (Connection conn = DatabaseManager.getConnection(); Statement st = conn.createStatement(); ResultSet rs = st.executeQuery("select count(*) from personaje")) {
            if (rs.next()) {
                return rs.getInt(1);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return 0;
    }

    private Personaje mapear(ResultSet rs) throws SQLException {
        Personaje p = new Personaje();
        p.setId(rs.getInt("id"));
        p.setNombre(rs.getString("nombre"));
        p.setClaseId(rs.getInt("clase_id"));
        p.setNivel(rs.getInt("nivel"));
        p.setFuerza(rs.getInt("fuerza"));
        p.setAgilidad(rs.getInt("agilidad"));
        p.setInteligencia(rs.getInt("inteligencia"));
        p.setAvatar(rs.getString("avatar"));
        return p;
    }

}
