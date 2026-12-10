/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package es.izquierdofp.heroforge.vista;

import es.izquierdofp.heroforge.datos.ObjetoDAO;
import es.izquierdofp.heroforge.modelo.Objeto;
import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import javax.swing.event.*;

/**
 *
 * @author BOSS
 */
public class PanelObjetos extends JPanel {

    private final Frame ventana;
    private final ObjetoModeloTabla modelo = new ObjetoModeloTabla();
    private final JTable tabla = new JTable(modelo);
    private final JTextField txtBuscar = new JTextField(20);
    private Runnable alCambiar;

    public PanelObjetos(Frame ventana) {
        this.ventana = ventana;
        setLayout(new BorderLayout(4, 4));

        tabla.setAutoCreateRowSorter(true);
        RarezaRenderer renderer = new RarezaRenderer();
        tabla.setDefaultRenderer(Object.class, renderer);
        tabla.setDefaultRenderer(Integer.class, renderer);
        tabla.setDefaultRenderer(Double.class, renderer);

        JButton btnNuevo = new JButton("Nuevo");
        JButton btnEditar = new JButton("Editar");
        JButton btnEliminar = new JButton("Eliminar");
        btnNuevo.addActionListener(e -> nuevo());
        btnEditar.addActionListener(e -> editar());
        btnEliminar.addActionListener(e -> eliminar());

        JPanel arriba = new JPanel(new FlowLayout(FlowLayout.LEFT));
        arriba.add(new JLabel("Buscar:"));
        arriba.add(txtBuscar);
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

        txtBuscar.getDocument().addDocumentListener(new DocumentListener() {
            @Override
            public void insertUpdate(DocumentEvent e) {
                cargar();
            }

            @Override
            public void removeUpdate(DocumentEvent e) {
                cargar();
            }

            @Override
            public void changedUpdate(DocumentEvent e) {
                cargar();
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
        String texto = txtBuscar.getText().trim();
        if (texto.isEmpty()) {
            modelo.cargar();
        } else {
            modelo.buscar(texto);
        }
    }

    private Objeto seleccionado() {
        int fila = tabla.getSelectedRow();
        if (fila < 0) {
            JOptionPane.showMessageDialog(this, "Selecciona un objeto de la tabla.");
            return null;
        }
        return modelo.getObjeto(tabla.convertRowIndexToModel(fila));
    }

    public void nuevo() {
        ObjetoDialogo d = new ObjetoDialogo(ventana, true);
        d.setVisible(true);
        if (d.isGuardado()) {
            cambiado();
        }
    }

    public void editar() {
        Objeto o = seleccionado();
        if (o == null) {
            return;
        }
        ObjetoDialogo d = new ObjetoDialogo(ventana, true);
        d.setObjeto(o);
        d.setVisible(true);
        if (d.isGuardado()) {
            cambiado();
        }
    }

    public void eliminar() {
        Objeto o = seleccionado();
        if (o == null) {
            return;
        }
        int respuesta = JOptionPane.showConfirmDialog(this,
                "¿Seguro que quieres borrar \"" + o.getNombre() + "\"?\nTambién se quitará de los inventarios.",
                "Borrar objeto", JOptionPane.YES_NO_OPTION, JOptionPane.WARNING_MESSAGE);
        if (respuesta != JOptionPane.YES_OPTION) {
            return;
        }
        if (new ObjetoDAO().eliminar(o.getId())) {
            cambiado();
        } else {
            JOptionPane.showMessageDialog(this, "No se ha podido borrar.", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void cambiado() {
        cargar();
        if (alCambiar != null) {
            alCambiar.run();
        }
    }

}
