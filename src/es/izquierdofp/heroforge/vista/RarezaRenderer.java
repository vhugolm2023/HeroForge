/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package es.izquierdofp.heroforge.vista;

import java.awt.*;
import javax.swing.*;
import javax.swing.table.*;

/**
 *
 * @author BOSS
 */
public class RarezaRenderer extends DefaultTableCellRenderer {

    public static Color colorDeRareza(String rareza) {
        if (rareza == null) {
            return null;
        }
        switch (rareza) {
            case "Común":
                return Color.GRAY;
            case "Rara":
                return new Color(30, 110, 230);
            case "Épica":
                return new Color(150, 60, 200);
            case "Legendaria":
                return new Color(240, 140, 0);
            default:
                return null;
        }
    }

    @Override
    public Component getTableCellRendererComponent(JTable tabla, Object valor, boolean seleccionada,
            boolean foco, int fila, int columna) {
        Component c = super.getTableCellRendererComponent(tabla, valor, seleccionada, foco, fila, columna);

        int filaModelo = tabla.convertRowIndexToModel(fila);
        TableModel modelo = tabla.getModel();
        String rareza = null;
        boolean negrita = false;

        if (modelo instanceof ObjetoModeloTabla) {
            rareza = ((ObjetoModeloTabla) modelo).getNombreRareza(filaModelo);
        } else if (modelo instanceof InventarioModeloTabla) {
            InventarioModeloTabla m = (InventarioModeloTabla) modelo;
            rareza = m.getNombreRareza(filaModelo);
            negrita = m.isEquipado(filaModelo);
        }

        Color color = colorDeRareza(rareza);
        if (!seleccionada) {
            c.setForeground(color != null ? color : tabla.getForeground());
        }
        c.setFont(negrita ? tabla.getFont().deriveFont(Font.BOLD) : tabla.getFont());
        return c;
    }

}
