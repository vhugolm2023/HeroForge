/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package es.izquierdofp.heroforge.vista;

import es.izquierdofp.heroforge.datos.*;
import es.izquierdofp.heroforge.modelo.*;
import java.util.*;
import javax.swing.table.AbstractTableModel;

/**
 *
 * @author BOSS
 */
public class InventarioModeloTabla extends AbstractTableModel {

    private final String[] columnas = {"Personaje", "Objeto", "Cantidad", "Equipado"};
    private List<Inventario> lista = new ArrayList<>();
    private Map<Integer, String> personajes = new HashMap<>();
    private Map<Integer, String> objetos = new HashMap<>();
    private Map<Integer, String> rarezaDeObjeto = new HashMap<>();

    private void cargarNombres() {
        personajes.clear();
        for (Personaje p : new PersonajeDAO().listar()) {
            personajes.put(p.getId(), p.getNombre());
        }
        Map<Integer, String> rarezas = new HashMap<>();
        for (Rareza r : new RarezaDAO().listar()) {
            rarezas.put(r.getId(), r.getNombre());
        }
        objetos.clear();
        rarezaDeObjeto.clear();
        for (Objeto o : new ObjetoDAO().listar()) {
            objetos.put(o.getId(), o.getNombre());
            rarezaDeObjeto.put(o.getId(), rarezas.get(o.getRarezaId()));
        }
    }

    public void cargar() {
        cargarNombres();
        lista = new InventarioDAO().listar();
        fireTableDataChanged();
    }

    public void cargarPorPersonaje(int personajeId) {
        cargarNombres();
        lista = new InventarioDAO().listarPorPersonaje(personajeId);
        fireTableDataChanged();
    }

    public Inventario getInventario(int fila) {
        return lista.get(fila);
    }

    public String getNombreRareza(int fila) {
        return rarezaDeObjeto.get(lista.get(fila).getObjetoId());
    }

    public boolean isEquipado(int fila) {
        return lista.get(fila).isEquipado();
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
        Inventario inv = lista.get(fila);
        switch (columna) {
            case 0:
                return personajes.get(inv.getPersonajeId());
            case 1:
                return objetos.get(inv.getObjetoId());
            case 2:
                return inv.getCantidad();
            default:
                return inv.isEquipado();
        }
    }

    @Override
    public Class<?> getColumnClass(int columna) {
        switch (columna) {
            case 2:
                return Integer.class;
            case 3:
                return Boolean.class;
            default:
                return String.class;
        }
    }

}
