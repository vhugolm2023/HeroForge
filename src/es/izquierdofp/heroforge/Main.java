/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package es.izquierdofp.heroforge;

import com.formdev.flatlaf.FlatLightLaf;
import java.sql.*;
import es.izquierdofp.heroforge.datos.DatabaseManager;
import es.izquierdofp.heroforge.vista.VentanaPrincipal;

/**
 *
 * @author victo
 */
public class Main {

    public static void main(String[] args) throws SQLException {

        DatabaseManager.inicializar();
        FlatLightLaf.setup();
        new VentanaPrincipal().setVisible(true);
    }

}
