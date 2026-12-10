/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package es.izquierdofp.heroforge.vista;

import es.izquierdofp.heroforge.datos.*;
import es.izquierdofp.heroforge.modelo.*;
import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

/**
 *
 * @author BOSS
 */
public class PanelInventario extends JPanel {
    
    private final Frame ventana;
    private final InventarioModeloTabla modelo = new InventarioModeloTabla();
    private final JTable tabla = new JTable(modelo);
    private Runnable alCambiar;

    public PanelInventario(Frame ventana) {
        this.ventana = ventana;
        setLayout(new BorderLayout(4, 4));

        tabla.setAutoCreateRowSorter(true);
        RarezaRenderer renderer = new RarezaRenderer();
        tabla.setDefaultRenderer(Object.class, renderer);
        tabla.setDefaultRenderer(Integer.class, renderer);

        JButton btnNuevo = new JButton("Nuevo");
        JButton btnEditar = new JButton("Editar");
        JButton btnEliminar = new JButton("Eliminar");
        btnNuevo.addActionListener(e -> nuevo());
        btnEditar.addActionListener(e -> editar());
        btnEliminar.addActionListener(e -> eliminar());

        JPanel arriba = new JPanel(new FlowLayout(FlowLayout.LEFT));
        arriba.add(btnNuevo);
        arriba.add(btnEditar);
        arriba.add(btnEliminar);

        JPopupMenu menu = new JPopupMenu();
        JMenuItem miEditar = new JMenuItem("Editar");
        JMenuItem miEliminar = new JMenuItem("Eliminar");
        miEditar.addActionListener(e -> editar());
        miEliminar.addActionListener(e -> eliminar());
        menu.add(miEditar);
        menu.add(miEliminar);
        tabla.setComponentPopupMenu(menu);
        tabla.addMouseListener(new MouseAdapter() {
            @Override
            public void mousePressed(MouseEvent e) {
                int fila = tabla.rowAtPoint(e.getPoint());
                if (fila >= 0 && SwingUtilities.isRightMouseButton(e)) {
                    tabla.setRowSelectionInterval(fila, fila);
                }
            }
        });

        add(arriba, BorderLayout.NORTH);
        add(new JScrollPane(tabla), BorderLayout.CENTER);
        cargar();
    }

    public void setAlCambiar(Runnable alCambiar) {
        this.alCambiar = alCambiar;
    }

    public JTable getTabla() {
        return tabla;
    }

    public void cargar() {
        modelo.cargar();
    }

    private Inventario seleccionado() {
        int fila = tabla.getSelectedRow();
        if (fila < 0) {
            JOptionPane.showMessageDialog(this, "Selecciona una fila del inventario.");
            return null;
        }
        return modelo.getInventario(tabla.convertRowIndexToModel(fila));
    }

    public void nuevo() {
        InventarioDialogo d = new InventarioDialogo(ventana, true);
        d.setVisible(true);
        if (d.isGuardado()) {
            cambiado();
        }
    }

    public void editar() {
        Inventario inv = seleccionado();
        if (inv == null) {
            return;
        }
        InventarioDialogo d = new InventarioDialogo(ventana, true);
        d.setInventario(inv);
        d.setVisible(true);
        if (d.isGuardado()) {
            cambiado();
        }
    }

    public void eliminar() {
        Inventario inv = seleccionado();
        if (inv == null) {
            return;
        }
        int respuesta = JOptionPane.showConfirmDialog(this,
                "¿Seguro que quieres quitar este objeto del inventario?",
                "Quitar del inventario", JOptionPane.YES_NO_OPTION, JOptionPane.WARNING_MESSAGE);
        if (respuesta != JOptionPane.YES_OPTION) {
            return;
        }
        if (new InventarioDAO().eliminar(inv.getId())) {
            cambiado();
        } else {
            JOptionPane.showMessageDialog(this, "No se ha podido quitar.", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void cambiado() {
        cargar();
        if (alCambiar != null) {
            alCambiar.run();
        }
    }
    
}
