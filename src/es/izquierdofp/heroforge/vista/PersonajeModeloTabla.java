/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package es.izquierdofp.heroforge.vista;

import es.izquierdofp.heroforge.datos.ClaseDAO;
import es.izquierdofp.heroforge.datos.PersonajeDAO;
import es.izquierdofp.heroforge.modelo.Personaje;
import java.util.ArrayList;
import java.util.List;
import javax.swing.table.AbstractTableModel;

/**
 *
 * @author victo
 */
public class PersonajeModeloTabla extends AbstractTableModel {

    private final String[] columnas = {"Nombre", "Clase", "Nivel", "Fuerza", "Agilidad", "Inteligencia"};
    private List<Personaje> lista = new ArrayList<>();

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
    public Object getValueAt(int fila, int columna) {
        Personaje p = lista.get(fila);
        ClaseDAO cdao = new ClaseDAO();

        switch (columna) {
            case 0:
                return p.getNombre();

            case 1:
                return cdao.obtener(p.getClaseId()).getNombre();

            case 2:
                return p.getNivel();

            case 3:
                return p.getFuerza();
            case 4:
                return p.getAgilidad();
            default:
                return p.getInteligencia();
        }
    }

    public void cargar() {
        lista = new PersonajeDAO().listar();
        fireTableDataChanged();
    }

    public Personaje getPersonaje(int fila) {
        return lista.get(fila);
    }

    @Override
    public Class<?> getColumnClass(int columna) {
        if (columna >= 2) {
            return Integer.class;
        }
        return String.class;
    }
    
    public void buscar(String texto){
        PersonajeDAO pdao= new PersonajeDAO();
        lista = pdao.buscar(texto);
        fireTableDataChanged();
    }

}
