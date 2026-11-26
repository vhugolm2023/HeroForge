/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package es.izquierdofp.heroforge.datos;
import java.io.File;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

/**
 *
 * @author victo
 */
public class DatabaseManager {

    private static String rutaBD = System.getProperty("user.home") + "/.heroforge/heroforge.db";

    public static void setRutaBD(String ruta) {
        rutaBD = ruta;
    }

    public static Connection getConnection() throws SQLException {
        Connection conn = DriverManager.getConnection("jdbc:sqlite:" + rutaBD);
        Statement st = conn.createStatement();
        st.execute("PRAGMA foreign_keys = ON");
        st.close();
        return conn;
    }

    public static void inicializar() {
        File carpeta = new File(rutaBD).getParentFile();
        if (carpeta != null) {
            carpeta.mkdirs();
        }
        try (Connection conn = getConnection(); Statement st = conn.createStatement()) {
            // aquí irán las tablas
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

}
