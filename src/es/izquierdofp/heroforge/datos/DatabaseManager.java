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
import java.sql.ResultSet;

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
            ResultSet rs = st.executeQuery("SELECT COUNT(*) FROM clase");
            boolean vacia = rs.next() && rs.getInt(1) == 0;
            rs.close();

            if (vacia) {
                st.execute("INSERT INTO clase (nombre) VALUES ('Guerrero'), ('Mago'), ('Pícaro'), ('Clérigo')");
                st.execute("INSERT INTO rareza (nombre) VALUES ('Común'), ('Rara'), ('Épica'), ('Legendaria')");
                st.execute("INSERT INTO personaje (nombre, clase_id, nivel, fuerza, agilidad, inteligencia) VALUES "
                        + "('Cha Hae-In', 1, 10, 18, 10, 6), "
                        + "('Go Gunhee', 2, 8, 6, 9, 18), "
                        + "('Beru', 3, 9, 9, 18, 10), "
                        + "('Yoo Jinho', 4, 7, 10, 8, 16), "
                        + "('Baek Yoonho', 1, 15, 20, 12, 8), "
                        + "('Sung Jinwoo', 3, 12, 11, 19, 12)");
                st.execute("INSERT INTO objeto (nombre, tipo, rareza_id, peso, bonus_fuerza, bonus_agilidad, bonus_inteligencia) VALUES "
                        + "('Daga de Cazador', 'Arma', 1, 1.5, 0, 2, 0), "
                        + "('Espada de Hierro', 'Arma', 1, 8, 2, 0, 0), "
                        + "('Colmillo de Kasaka', 'Arma', 2, 4, 0, 4, 0), "
                        + "('Knight Killer', 'Arma', 3, 2, 0, 5, 0), "
                        + "('Hacha del Gigante', 'Arma', 3, 15, 6, 0, 0), "
                        + "('Daga del Rey Demonio', 'Arma', 4, 3, 4, 6, 0), "
                        + "('Armadura de Cuero', 'Armadura', 1, 6, 0, 2, 0), "
                        + "('Cota de Malla', 'Armadura', 2, 14, 3, 0, 0), "
                        + "('Tunica del Sabio', 'Armadura', 3, 3, 0, 0, 4), "
                        + "('Pocion de Vida', 'Poción', 1, 0.5, 0, 0, 0), "
                        + "('Pocion de Mana', 'Poción', 2, 0.5, 0, 0, 2), "
                        + "('Orbe de la Avaricia', 'Amuleto', 4, 1, 3, 3, 3)");
                st.execute("INSERT INTO habilidad (personaje_id, nombre, nivel, descripcion) VALUES "
                        + "(1, 'Esgrima Veloz', 4, 'Ataques de espada rapidos y precisos'), "
                        + "(1, 'Sentido del Mana', 3, 'Percibe el poder de otros cazadores'), "
                        + "(2, 'Presion de Mana', 5, 'Aplasta a los enemigos con su poder'), "
                        + "(2, 'Barrera Arcana', 3, 'Crea un escudo de energia'), "
                        + "(3, 'Garras Afiladas', 3, 'Ataques cuerpo a cuerpo muy rapidos'), "
                        + "(3, 'Regeneracion', 2, 'Recupera vida poco a poco'), "
                        + "(3, 'Vuelo', 2, 'Se desplaza por el aire'), "
                        + "(4, 'Escudo Protector', 3, 'Protege a sus aliados'), "
                        + "(4, 'Provocacion', 2, 'Atrae el ataque de los enemigos'), "
                        + "(5, 'Garra de Tigre', 4, 'Un zarpazo de gran fuerza'), "
                        + "(5, 'Rugido', 3, 'Intimida a los enemigos cercanos'), "
                        + "(5, 'Furia Salvaje', 2, 'Aumenta su fuerza en combate'), "
                        + "(6, 'Extraccion de Sombras', 5, 'Convierte enemigos derrotados en aliados'), "
                        + "(6, 'Intercambio de Sombras', 4, 'Cambia de lugar con una sombra'), "
                        + "(6, 'Sigilo', 3, 'Se mueve sin ser detectado'), "
                        + "(6, 'Ejercito de Sombras', 5, 'Invoca a todas sus sombras')");

                st.execute("INSERT INTO inventario (personaje_id, objeto_id, cantidad, equipado) VALUES "
                        + "(1, 2, 1, 1), "
                        + "(1, 8, 1, 1), "
                        + "(1, 10, 3, 0), "
                        + "(2, 9, 1, 1), "
                        + "(2, 12, 1, 1), "
                        + "(3, 4, 1, 1), "
                        + "(3, 7, 1, 1), "
                        + "(4, 8, 1, 1), "
                        + "(4, 3, 1, 1), "
                        + "(5, 5, 1, 1), "
                        + "(5, 7, 1, 1), "
                        + "(6, 6, 1, 1), "
                        + "(6, 1, 1, 0), "
                        + "(6, 12, 1, 1), "
                        + "(6, 11, 2, 0)");
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

}
