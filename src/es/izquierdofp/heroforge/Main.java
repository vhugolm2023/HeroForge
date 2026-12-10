/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package es.izquierdofp.heroforge;

import com.formdev.flatlaf.FlatLightLaf;
import java.sql.*;
import es.izquierdofp.heroforge.datos.DatabaseManager;
import es.izquierdofp.heroforge.vista.VentanaPrincipal;
import javax.swing.UIManager;

/**
 *
 * @author victo
 */
public class Main {

    public static void main(String[] args) throws SQLException {

        DatabaseManager.inicializar();
        FlatLightLaf.setup();
        UIManager.put("OptionPane.yesButtonText", "Sí");
        UIManager.put("OptionPane.noButtonText", "No");
        UIManager.put("OptionPane.cancelButtonText", "Cancelar");
        UIManager.put("OptionPane.okButtonText", "Aceptar");
        new VentanaPrincipal().setVisible(true);
    }

}
