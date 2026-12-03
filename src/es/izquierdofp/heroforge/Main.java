/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package es.izquierdofp.heroforge;

import java.sql.*;
import es.izquierdofp.heroforge.datos.DatabaseManager;

/**
 *
 * @author victo
 */
public class Main {

    public static void main(String[] args) throws SQLException {
        DatabaseManager.inicializar();
        Connection conn = DatabaseManager.getConnection();
        Statement st = conn.createStatement();
        ResultSet rs = st.executeQuery("SELECT COUNT(*) FROM inventario");
        rs.next();
        System.out.println("Filas de inventario: " + rs.getInt(1));
        conn.close();
    }

}
