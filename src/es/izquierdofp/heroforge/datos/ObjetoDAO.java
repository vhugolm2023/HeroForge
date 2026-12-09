/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package es.izquierdofp.heroforge.datos;

import es.izquierdofp.heroforge.modelo.Objeto;
import java.sql.*;
import java.util.*;

/**
 *
 * @author BOSS
 */
public class ObjetoDAO {

    private Objeto leerObjeto(ResultSet rs) throws SQLException {
        Objeto o = new Objeto();
        o.setId(rs.getInt("id"));
        o.setNombre(rs.getString("nombre"));
        o.setTipo(rs.getString("tipo"));
        o.setRarezaId(rs.getInt("rareza_id"));
        o.setPeso(rs.getDouble("peso"));
        o.setBonusFuerza(rs.getInt("bonus_fuerza"));
        o.setBonusAgilidad(rs.getInt("bonus_agilidad"));
        o.setBonusInteligencia(rs.getInt("bonus_inteligencia"));
        return o;
    }

    public List<Objeto> listar() {
        List<Objeto> lista = new ArrayList<>();
        String sql = "SELECT * FROM objeto ORDER BY nombre";
        try (Connection conn = DatabaseManager.getConnection(); Statement st = conn.createStatement(); ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                lista.add(leerObjeto(rs));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return lista;
    }

    public List<Objeto> buscar(String texto) {
        List<Objeto> lista = new ArrayList<>();
        String sql = "SELECT * FROM objeto WHERE nombre LIKE ? OR tipo LIKE ? ORDER BY nombre";
        try (Connection conn = DatabaseManager.getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, "%" + texto + "%");
            ps.setString(2, "%" + texto + "%");
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    lista.add(leerObjeto(rs));
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return lista;
    }

    public Objeto obtener(int id) {
        String sql = "SELECT * FROM objeto WHERE id = ?";
        try (Connection conn = DatabaseManager.getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return leerObjeto(rs);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    public int insertar(Objeto o) {
        String sql = "INSERT INTO objeto (nombre, tipo, rareza_id, peso, bonus_fuerza, bonus_agilidad, bonus_inteligencia) VALUES (?, ?, ?, ?, ?, ?, ?)";
        try (Connection conn = DatabaseManager.getConnection(); PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, o.getNombre());
            ps.setString(2, o.getTipo());
            ps.setInt(3, o.getRarezaId());
            ps.setDouble(4, o.getPeso());
            ps.setInt(5, o.getBonusFuerza());
            ps.setInt(6, o.getBonusAgilidad());
            ps.setInt(7, o.getBonusInteligencia());
            ps.executeUpdate();
            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) {
                    int id = rs.getInt(1);
                    o.setId(id);
                    return id;
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return -1;
    }

    public boolean actualizar(Objeto o) {
        String sql = "UPDATE objeto SET nombre = ?, tipo = ?, rareza_id = ?, peso = ?, bonus_fuerza = ?, bonus_agilidad = ?, bonus_inteligencia = ? WHERE id = ?";
        try (Connection conn = DatabaseManager.getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, o.getNombre());
            ps.setString(2, o.getTipo());
            ps.setInt(3, o.getRarezaId());
            ps.setDouble(4, o.getPeso());
            ps.setInt(5, o.getBonusFuerza());
            ps.setInt(6, o.getBonusAgilidad());
            ps.setInt(7, o.getBonusInteligencia());
            ps.setInt(8, o.getId());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean eliminar(int id) {
        String sql = "DELETE FROM objeto WHERE id = ?";
        try (Connection conn = DatabaseManager.getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public int contar() {
        String sql = "SELECT COUNT(*) FROM objeto";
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
