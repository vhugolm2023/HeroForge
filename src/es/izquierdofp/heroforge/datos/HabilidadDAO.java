/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package es.izquierdofp.heroforge.datos;

import es.izquierdofp.heroforge.modelo.Habilidad;
import java.sql.*;
import java.util.*;

/**
 *
 * @author BOSS
 */
public class HabilidadDAO {

    private Habilidad leerHabilidad(ResultSet rs) throws SQLException {
        Habilidad h = new Habilidad();
        h.setId(rs.getInt("id"));
        h.setPersonajeId(rs.getInt("personaje_id"));
        h.setNombre(rs.getString("nombre"));
        h.setNivel(rs.getInt("nivel"));
        h.setDescripcion(rs.getString("descripcion"));
        return h;
    }

    public List<Habilidad> listar() {
        List<Habilidad> lista = new ArrayList<>();
        String sql = "SELECT * FROM habilidad ORDER BY personaje_id, nombre";
        try (Connection conn = DatabaseManager.getConnection(); Statement st = conn.createStatement(); ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                lista.add(leerHabilidad(rs));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return lista;
    }

    public List<Habilidad> buscar(String texto) {
        List<Habilidad> lista = new ArrayList<>();
        String sql = "SELECT * FROM habilidad WHERE nombre LIKE ? OR descripcion LIKE ? ORDER BY personaje_id, nombre";
        try (Connection conn = DatabaseManager.getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, "%" + texto + "%");
            ps.setString(2, "%" + texto + "%");
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    lista.add(leerHabilidad(rs));
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return lista;
    }

    public Habilidad obtener(int id) {
        String sql = "SELECT * FROM habilidad WHERE id = ?";
        try (Connection conn = DatabaseManager.getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return leerHabilidad(rs);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    public List<Habilidad> listarPorPersonaje(int personajeId) {
        List<Habilidad> lista = new ArrayList<>();
        String sql = "SELECT * FROM habilidad WHERE personaje_id = ? ORDER BY nombre";
        try (Connection conn = DatabaseManager.getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, personajeId);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    lista.add(leerHabilidad(rs));
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return lista;
    }

    private boolean cabeOtraHabilidad(Connection conn, int personajeId) throws SQLException {
        int nivel;
        try (PreparedStatement ps = conn.prepareStatement("SELECT nivel FROM personaje WHERE id = ?")) {
            ps.setInt(1, personajeId);
            try (ResultSet rs = ps.executeQuery()) {
                if (!rs.next()) {
                    return false;
                }
                nivel = rs.getInt(1);
            }
        }
        int cuantas;
        try (PreparedStatement ps = conn.prepareStatement("SELECT COUNT(*) FROM habilidad WHERE personaje_id = ?")) {
            ps.setInt(1, personajeId);
            try (ResultSet rs = ps.executeQuery()) {
                rs.next();
                cuantas = rs.getInt(1);
            }
        }
        return cuantas < nivel;
    }

    public int insertar(Habilidad h) {
        String sql = "INSERT INTO habilidad (personaje_id, nombre, nivel, descripcion) VALUES (?, ?, ?, ?)";
        try (Connection conn = DatabaseManager.getConnection()) {
            if (!cabeOtraHabilidad(conn, h.getPersonajeId())) {
                return -1;
            }
            try (PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
                ps.setInt(1, h.getPersonajeId());
                ps.setString(2, h.getNombre());
                ps.setInt(3, h.getNivel());
                ps.setString(4, h.getDescripcion());
                ps.executeUpdate();
                try (ResultSet rs = ps.getGeneratedKeys()) {
                    if (rs.next()) {
                        int id = rs.getInt(1);
                        h.setId(id);
                        return id;
                    }
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return -1;
    }

    public boolean actualizar(Habilidad h) {
        String sql = "UPDATE habilidad SET personaje_id = ?, nombre = ?, nivel = ?, descripcion = ? WHERE id = ?";
        try (Connection conn = DatabaseManager.getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, h.getPersonajeId());
            ps.setString(2, h.getNombre());
            ps.setInt(3, h.getNivel());
            ps.setString(4, h.getDescripcion());
            ps.setInt(5, h.getId());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean eliminar(int id) {
        String sql = "DELETE FROM habilidad WHERE id = ?";
        try (Connection conn = DatabaseManager.getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public int contar() {
        String sql = "SELECT COUNT(*) FROM habilidad";
        try (Connection conn = DatabaseManager.getConnection(); Statement st = conn.createStatement(); ResultSet rs = st.executeQuery(sql)) {
            if (rs.next()) {
                return rs.getInt(1);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return 0;
    }

}
