/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package es.izquierdofp.heroforge.datos;

import es.izquierdofp.heroforge.modelo.Inventario;
import java.sql.*;
import java.util.*;

/**
 *
 * @author BOSS
 */
public class InventarioDAO {

    private Inventario leerInventario(ResultSet rs) throws SQLException {
        Inventario inv = new Inventario();
        inv.setId(rs.getInt("id"));
        inv.setPersonajeId(rs.getInt("personaje_id"));
        inv.setObjetoId(rs.getInt("objeto_id"));
        inv.setCantidad(rs.getInt("cantidad"));
        inv.setEquipado(rs.getInt("equipado") == 1);
        return inv;
    }

    private List<Inventario> consultarLista(String sql, Integer parametro) {
        List<Inventario> lista = new ArrayList<>();
        try (Connection conn = DatabaseManager.getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {
            if (parametro != null) {
                ps.setInt(1, parametro);
            }
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    lista.add(leerInventario(rs));
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return lista;
    }

    public List<Inventario> listar() {
        return consultarLista("SELECT * FROM inventario ORDER BY personaje_id, objeto_id", null);
    }

    public List<Inventario> listarPorPersonaje(int personajeId) {
        return consultarLista("SELECT * FROM inventario WHERE personaje_id = ? ORDER BY objeto_id", personajeId);
    }

    public List<Inventario> listarPorObjeto(int objetoId) {
        return consultarLista("SELECT * FROM inventario WHERE objeto_id = ? ORDER BY personaje_id", objetoId);
    }

    public Inventario obtener(int id) {
        String sql = "SELECT * FROM inventario WHERE id = ?";
        try (Connection conn = DatabaseManager.getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return leerInventario(rs);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    private boolean cumpleReglas(Connection conn, Inventario inv) throws SQLException {
        int fuerza;
        try (PreparedStatement ps = conn.prepareStatement("SELECT fuerza FROM personaje WHERE id = ?")) {
            ps.setInt(1, inv.getPersonajeId());
            try (ResultSet rs = ps.executeQuery()) {
                if (!rs.next()) {
                    return false;
                }
                fuerza = rs.getInt(1);
            }
        }

        double pesoObjeto;
        String tipo;
        try (PreparedStatement ps = conn.prepareStatement("SELECT peso, tipo FROM objeto WHERE id = ?")) {
            ps.setInt(1, inv.getObjetoId());
            try (ResultSet rs = ps.executeQuery()) {
                if (!rs.next()) {
                    return false;
                }
                pesoObjeto = rs.getDouble("peso");
                tipo = rs.getString("tipo");
            }
        }

        double pesoQueLleva;
        String sqlPeso = "SELECT COALESCE(SUM(o.peso * i.cantidad), 0) FROM inventario i "
                + "JOIN objeto o ON o.id = i.objeto_id WHERE i.personaje_id = ? AND i.id <> ?";
        try (PreparedStatement ps = conn.prepareStatement(sqlPeso)) {
            ps.setInt(1, inv.getPersonajeId());
            ps.setInt(2, inv.getId());
            try (ResultSet rs = ps.executeQuery()) {
                rs.next();
                pesoQueLleva = rs.getDouble(1);
            }
        }
        if (pesoQueLleva + pesoObjeto * inv.getCantidad() > fuerza * 5) {
            return false;
        }

        if (inv.isEquipado() && (tipo.equals("Arma") || tipo.equals("Armadura"))) {
            String sqlEquipado = "SELECT COUNT(*) FROM inventario i JOIN objeto o ON o.id = i.objeto_id "
                    + "WHERE i.personaje_id = ? AND i.equipado = 1 AND o.tipo = ? AND i.id <> ?";
            try (PreparedStatement ps = conn.prepareStatement(sqlEquipado)) {
                ps.setInt(1, inv.getPersonajeId());
                ps.setString(2, tipo);
                ps.setInt(3, inv.getId());
                try (ResultSet rs = ps.executeQuery()) {
                    rs.next();
                    if (rs.getInt(1) > 0) {
                        return false;
                    }
                }
            }
        }
        return true;
    }

    public int insertar(Inventario inv) {
        String sql = "INSERT INTO inventario (personaje_id, objeto_id, cantidad, equipado) VALUES (?, ?, ?, ?)";
        try (Connection conn = DatabaseManager.getConnection()) {
            if (!cumpleReglas(conn, inv)) {
                return -1;
            }
            try (PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
                ps.setInt(1, inv.getPersonajeId());
                ps.setInt(2, inv.getObjetoId());
                ps.setInt(3, inv.getCantidad());
                ps.setInt(4, inv.isEquipado() ? 1 : 0);
                ps.executeUpdate();
                try (ResultSet rs = ps.getGeneratedKeys()) {
                    if (rs.next()) {
                        int id = rs.getInt(1);
                        inv.setId(id);
                        return id;
                    }
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return -1;
    }

    public boolean actualizar(Inventario inv) {
        String sql = "UPDATE inventario SET personaje_id = ?, objeto_id = ?, cantidad = ?, equipado = ? WHERE id = ?";
        try (Connection conn = DatabaseManager.getConnection()) {
            if (!cumpleReglas(conn, inv)) {
                return false;
            }
            try (PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.setInt(1, inv.getPersonajeId());
                ps.setInt(2, inv.getObjetoId());
                ps.setInt(3, inv.getCantidad());
                ps.setInt(4, inv.isEquipado() ? 1 : 0);
                ps.setInt(5, inv.getId());
                return ps.executeUpdate() > 0;
            }
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean eliminar(int id) {
        String sql = "DELETE FROM inventario WHERE id = ?";
        try (Connection conn = DatabaseManager.getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public int contar() {
        String sql = "SELECT COUNT(*) FROM inventario";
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
