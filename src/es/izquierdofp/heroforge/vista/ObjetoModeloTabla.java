/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package es.izquierdofp.heroforge.vista;

import es.izquierdofp.heroforge.datos.ObjetoDAO;
import es.izquierdofp.heroforge.datos.RarezaDAO;
import es.izquierdofp.heroforge.modelo.Objeto;
import es.izquierdofp.heroforge.modelo.Rareza;
import java.util.*;
import javax.swing.table.AbstractTableModel;

/**
 *
 * @author BOSS
 */
public class ObjetoModeloTabla extends AbstractTableModel {

    private final String[] columnas = {"Nombre", "Tipo", "Rareza", "Peso", "Bonus fuerza", "Bonus agilidad", "Bonus inteligencia"};
    private List<Objeto> lista = new ArrayList<>();
    private Map<Integer, String> rarezas = new HashMap<>();

    private void cargarRarezas() {
        rarezas.clear();
        for (Rareza r : new RarezaDAO().listar()) {
            rarezas.put(r.getId(), r.getNombre());
        }
    }

    public void cargar() {
        cargarRarezas();
        lista = new ObjetoDAO().listar();
        fireTableDataChanged();
    }

    public void buscar(String texto) {
        cargarRarezas();
        lista = new ObjetoDAO().buscar(texto);
        fireTableDataChanged();
    }

    public Objeto getObjeto(int fila) {
        return lista.get(fila);
    }

    public String getNombreRareza(int fila) {
        return rarezas.get(lista.get(fila).getRarezaId());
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
    public Object getValueAt(int fila, int columna) {
        Objeto o = lista.get(fila);
        switch (columna) {
            case 0:
                return o.getNombre();
            case 1:
                return o.getTipo();
            case 2:
                return rarezas.get(o.getRarezaId());
            case 3:
                return o.getPeso();
            case 4:
                return o.getBonusFuerza();
            case 5:
                return o.getBonusAgilidad();
            default:
                return o.getBonusInteligencia();
        }
    }

    @Override
    public Class<?> getColumnClass(int columna) {
        switch (columna) {
            case 3:
                return Double.class;
            case 4:
            case 5:
            case 6:
                return Integer.class;
            default:
                return String.class;
        }
    }

}
