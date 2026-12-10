/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package es.izquierdofp.heroforge.vista;

import es.izquierdofp.heroforge.datos.*;
import es.izquierdofp.heroforge.modelo.*;
import java.awt.*;
import java.awt.event.*;
import java.util.*;
import java.util.List;
import javax.swing.*;

/**
 *
 * @author BOSS
 */
public class PanelHabilidades extends JPanel {

    private final Frame ventana;
    private final HabilidadModeloTabla modelo = new HabilidadModeloTabla();
    private final JTable tabla = new JTable(modelo);
    private List<Habilidad> lista = new ArrayList<>();
    private int personajeId = -1;
    private Runnable alCambiar;

    public PanelHabilidades(Frame ventana) {
        this.ventana = ventana;
        setLayout(new BorderLayout(4, 4));
        setBorder(BorderFactory.createTitledBorder("Habilidades del personaje"));

        JButton btnAnadir = new JButton("Añadir");
        JButton btnEditar = new JButton("Editar");
        JButton btnQuitar = new JButton("Quitar");
        btnAnadir.addActionListener(e -> anadir());
        btnEditar.addActionListener(e -> editar());
        btnQuitar.addActionListener(e -> quitar());

        JPanel botones = new JPanel(new FlowLayout(FlowLayout.LEFT));
        botones.add(btnAnadir);
        botones.add(btnEditar);
        botones.add(btnQuitar);

        JPopupMenu menu = new JPopupMenu();
        JMenuItem miEditar = new JMenuItem("Editar");
        JMenuItem miQuitar = new JMenuItem("Quitar");
        miEditar.addActionListener(e -> editar());
        miQuitar.addActionListener(e -> quitar());
        menu.add(miEditar);
        menu.add(miQuitar);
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

        add(botones, BorderLayout.NORTH);
        add(new JScrollPane(tabla), BorderLayout.CENTER);
    }

    public void setAlCambiar(Runnable alCambiar) {
        this.alCambiar = alCambiar;
    }

    public void setPersonaje(int personajeId) {
        this.personajeId = personajeId;
        lista = new HabilidadDAO().listarPorPersonaje(personajeId);
        modelo.cargar(personajeId);
    }

    public void vaciar() {
        personajeId = -1;
        lista = new ArrayList<>();
        modelo.vaciar();
    }

    private Habilidad seleccionada() {
        int fila = tabla.getSelectedRow();
        if (fila < 0) {
            JOptionPane.showMessageDialog(this, "Selecciona una habilidad.");
            return null;
        }
        return lista.get(fila);
    }

    private void anadir() {
        if (personajeId == -1) {
            JOptionPane.showMessageDialog(this, "Selecciona primero un personaje en la tabla de arriba.");
            return;
        }
        HabilidadDialogo d = new HabilidadDialogo(ventana, true);
        d.setPersonajeId(personajeId);
        d.setVisible(true);
        if (d.isGuardado()) {
            cambiado();
        }
    }

    private void editar() {
        Habilidad h = seleccionada();
        if (h == null) {
            return;
        }
        HabilidadDialogo d = new HabilidadDialogo(ventana, true);
        d.setHabilidad(h);
        d.setVisible(true);
        if (d.isGuardado()) {
            cambiado();
        }
    }

    private void quitar() {
        Habilidad h = seleccionada();
        if (h == null) {
            return;
        }
        int respuesta = JOptionPane.showConfirmDialog(this,
                "¿Seguro que quieres quitar la habilidad \"" + h.getNombre() + "\"?",
                "Quitar habilidad", JOptionPane.YES_NO_OPTION, JOptionPane.WARNING_MESSAGE);
        if (respuesta != JOptionPane.YES_OPTION) {
            return;
        }
        if (new HabilidadDAO().eliminar(h.getId())) {
            cambiado();
        } else {
            JOptionPane.showMessageDialog(this, "No se ha podido quitar.", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void cambiado() {
        setPersonaje(personajeId);
        if (alCambiar != null) {
            alCambiar.run();
        }
    }

}
