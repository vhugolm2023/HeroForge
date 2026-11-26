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
            st.execute("CREATE TABLE IF NOT EXISTS clase ("
                    + "id INTEGER PRIMARY KEY AUTOINCREMENT, "
                    + "nombre TEXT NOT NULL UNIQUE)");

            st.execute("CREATE TABLE IF NOT EXISTS rareza ("
                    + "id INTEGER PRIMARY KEY AUTOINCREMENT, "
                    + "nombre TEXT NOT NULL UNIQUE)");
            st.execute("CREATE TABLE IF NOT EXISTS personaje ("
                    + "id INTEGER PRIMARY KEY AUTOINCREMENT, "
                    + "nombre TEXT NOT NULL UNIQUE, "
                    + "clase_id INTEGER NOT NULL REFERENCES clase(id) ON DELETE RESTRICT, "
                    + "nivel INTEGER NOT NULL CHECK (nivel BETWEEN 1 AND 20), "
                    + "fuerza INTEGER NOT NULL CHECK (fuerza BETWEEN 1 AND 20), "
                    + "agilidad INTEGER NOT NULL CHECK (agilidad BETWEEN 1 AND 20), "
                    + "inteligencia INTEGER NOT NULL CHECK (inteligencia BETWEEN 1 AND 20), "
                    + "avatar TEXT)");
            st.execute("CREATE TABLE IF NOT EXISTS objeto ("
                    + "id INTEGER PRIMARY KEY AUTOINCREMENT, "
                    + "nombre TEXT NOT NULL UNIQUE, "
                    + "tipo TEXT NOT NULL CHECK (tipo IN ('Arma','Armadura','Poción','Amuleto')), "
                    + "rareza_id INTEGER NOT NULL REFERENCES rareza(id) ON DELETE RESTRICT, "
                    + "peso REAL NOT NULL CHECK (peso >= 0), "
                    + "bonus_fuerza INTEGER NOT NULL DEFAULT 0, "
                    + "bonus_agilidad INTEGER NOT NULL DEFAULT 0, "
                    + "bonus_inteligencia INTEGER NOT NULL DEFAULT 0)");
            st.execute("CREATE TABLE IF NOT EXISTS inventario ("
                    + "id INTEGER PRIMARY KEY AUTOINCREMENT, "
                    + "personaje_id INTEGER NOT NULL REFERENCES personaje(id) ON DELETE CASCADE, "
                    + "objeto_id INTEGER NOT NULL REFERENCES objeto(id) ON DELETE CASCADE, "
                    + "cantidad INTEGER NOT NULL CHECK (cantidad >= 1), "
                    + "equipado INTEGER NOT NULL DEFAULT 0 CHECK (equipado IN (0,1)), "
                    + "UNIQUE (personaje_id, objeto_id))");

            st.execute("CREATE TABLE IF NOT EXISTS habilidad ("
                    + "id INTEGER PRIMARY KEY AUTOINCREMENT, "
                    + "personaje_id INTEGER NOT NULL REFERENCES personaje(id) ON DELETE CASCADE, "
                    + "nombre TEXT NOT NULL, "
                    + "nivel INTEGER NOT NULL CHECK (nivel BETWEEN 1 AND 5), "
                    + "descripcion TEXT, "
                    + "UNIQUE (personaje_id, nombre))");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

}
