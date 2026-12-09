/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package es.izquierdofp.heroforge.vista;

import javax.swing.table.AbstractTableModel;
import es.izquierdofp.heroforge.datos.HabilidadDAO;
import es.izquierdofp.heroforge.modelo.Habilidad;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author victo
 */
public class HabilidadModeloTabla extends AbstractTableModel {

    private final String[] columnas = {"Nombre", "Nivel", "Descripcion"};
    private List<Habilidad> lista = new ArrayList<>();

    public void cargar(int personajeId) {
        lista = new HabilidadDAO().listarPorPersonaje(personajeId);
        fireTableDataChanged();
    }

    public void vaciar() {
        lista = new ArrayList<>();
        fireTableDataChanged();
    }

    @Override
    public int getRowCount() {
        return lista.size();
    }

    @Override
    public int getColumnCount() {
        return columnas.length;
    }

    @Override
    public String getColumnName(int columna) {
        return columnas[columna];
    }

    @Override
    public Class<?> getColumnClass(int columna) {
        if (columna == 1) {
            return Integer.class;
        }
        return String.class;
    }

    @Override
    public Object getValueAt(int fila, int columna) {
        Habilidad h = lista.get(fila);
        switch (columna) {
            case 0:
                return h.getNombre();
            case 1:
                return h.getNivel();
            default:
                return h.getDescripcion();
        }
    }

}
