/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package es.izquierdofp.heroforge.vista;

import com.formdev.flatlaf.FlatDarkLaf;
import com.formdev.flatlaf.FlatLightLaf;
import es.izquierdofp.heroforge.datos.EstadisticasDAO;
import es.izquierdofp.heroforge.datos.PersonajeDAO;
import es.izquierdofp.heroforge.modelo.Personaje;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.io.File;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.text.SimpleDateFormat;
import java.util.Date;
import javax.swing.JFileChooser;
import javax.swing.JOptionPane;
import javax.swing.SwingUtilities;
import javax.swing.SwingWorker;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import javax.swing.filechooser.FileNameExtensionFilter;

/**
 *
 * @author victo
 */
public class VentanaPrincipal extends javax.swing.JFrame {

    private PersonajeModeloTabla modelo;
    private String datosEstado = "";
    private PanelHabilidades panelHabilidades;
    private PanelObjetos panelObjetos;
    private PanelInventario panelInventario;

    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(VentanaPrincipal.class.getName());

    /**
     * Creates new form VentanaPrincipal
     */
    public VentanaPrincipal() {
        initComponents();
        setSize(1000, 650);
        setLocationRelativeTo(null);

        modelo = new PersonajeModeloTabla();
        jTable1.setModel(modelo);
        modelo.addTableModelListener(e -> actualizarEstado());
        modelo.cargar();
        jTable1.setAutoCreateRowSorter(true);

        jTextField1.getDocument().addDocumentListener(new DocumentListener() {
            @Override
            public void insertUpdate(DocumentEvent e) {
                modelo.buscar(jTextField1.getText());
            }

            @Override
            public void removeUpdate(DocumentEvent e) {
                modelo.buscar(jTextField1.getText());
            }

            @Override
            public void changedUpdate(DocumentEvent e) {
                modelo.buscar(jTextField1.getText());
            }
        });

        jTable1.addMouseListener(new MouseAdapter() {
            @Override
            public void mousePressed(MouseEvent e) {
                if (SwingUtilities.isRightMouseButton(e)) {
                    int fila = jTable1.rowAtPoint(e.getPoint());
                    if (fila >= 0) {
                        jTable1.setRowSelectionInterval(fila, fila);
                    }
                }
            }
        });

        panelHabilidades = new PanelHabilidades(this);
        panelHabilidades.setAlCambiar(() -> actualizarEstado());
        jPanel1.remove(jScrollPane1);
        javax.swing.JSplitPane division = new javax.swing.JSplitPane(javax.swing.JSplitPane.VERTICAL_SPLIT, jScrollPane1, panelHabilidades);
        division.setResizeWeight(0.7);
        jPanel1.add(division, java.awt.BorderLayout.CENTER);

        actualizarEstado();

        jTable1.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                actualizarEstado();
                int fila = jTable1.getSelectedRow();
                if (fila >= 0) {
                    Personaje p = modelo.getPersonaje(jTable1.convertRowIndexToModel(fila));
                    panelHabilidades.setPersonaje(p.getId());
                } else {
                    panelHabilidades.vaciar();
                }
            }
        });

        panelObjetos = new PanelObjetos(this);
        panelObjetos.setAlCambiar(() -> actualizarEstado());
        jPanel2.setLayout(new java.awt.BorderLayout());
        jPanel2.add(panelObjetos);

        panelInventario = new PanelInventario(this);
        panelInventario.setAlCambiar(() -> actualizarEstado());
        jPanel3.setLayout(new java.awt.BorderLayout());
        jPanel3.add(panelInventario);
        jTabbedPane1.addChangeListener(e -> {
            panelObjetos.cargar();
            panelInventario.cargar();
        });
        getContentPane().add(lblEstado, java.awt.BorderLayout.SOUTH);

        new javax.swing.Timer(1000, e -> mostrarEstado()).start();
    }

    private void actualizarEstado() {
        int personajes = new PersonajeDAO().contar();
        int objetos = 0;
        for (int n : new EstadisticasDAO().objetosPorRareza().values()) {
            objetos += n;
        }
        String peso = "-";
        int fila = jTable1.getSelectedRow();
        if (fila >= 0) {
            Personaje p = modelo.getPersonaje(jTable1.convertRowIndexToModel(fila));
            peso = new EstadisticasDAO().pesoTotal(p.getId()) + " kg";
        }
        datosEstado = "Personajes: " + personajes + "  |  Objetos: " + objetos + "  |  Peso del personaje: " + peso;
        mostrarEstado();
    }

    private void mostrarEstado() {
        String hora = new SimpleDateFormat("HH:mm:ss").format(new Date());
        lblEstado.setText(datosEstado + "  |  " + hora);
    }

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        popupTabla = new javax.swing.JPopupMenu();
        popEditar = new javax.swing.JMenuItem();
        popEliminar = new javax.swing.JMenuItem();
        jTabbedPane1 = new javax.swing.JTabbedPane();
        jPanel1 = new javax.swing.JPanel();
        jScrollPane1 = new javax.swing.JScrollPane();
        jTable1 = new javax.swing.JTable();
        jTextField1 = new javax.swing.JTextField();
        lblEstado = new javax.swing.JLabel();
        jPanel2 = new javax.swing.JPanel();
        jPanel3 = new javax.swing.JPanel();
        jMenuBar1 = new javax.swing.JMenuBar();
        jMenu1 = new javax.swing.JMenu();
        itemExportarCSV = new javax.swing.JMenuItem();
        itemSalir = new javax.swing.JMenuItem();
        jMenu2 = new javax.swing.JMenu();
        itemNuevo = new javax.swing.JMenuItem();
        itemEditar = new javax.swing.JMenuItem();
        itemEliminar = new javax.swing.JMenuItem();
        itemCatalogos = new javax.swing.JMenuItem();
        jMenu3 = new javax.swing.JMenu();
        itemTemaOscuro = new javax.swing.JCheckBoxMenuItem();
        itemFicha = new javax.swing.JMenuItem();
        jMenu4 = new javax.swing.JMenu();
        itemAcercaDe = new javax.swing.JMenuItem();

        popEditar.setText("Editar");
        popEditar.addActionListener(this::popEditarActionPerformed);
        popupTabla.add(popEditar);

        popEliminar.setText("Eliminar");
        popEliminar.addActionListener(this::popEliminarActionPerformed);
        popupTabla.add(popEliminar);

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("HeroForge");

        jPanel1.setLayout(new java.awt.BorderLayout());

        jTable1.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Title 1", "Title 2", "Title 3", "Title 4"
            }
        ));
        jTable1.setComponentPopupMenu(popupTabla);
        jScrollPane1.setViewportView(jTable1);

        jPanel1.add(jScrollPane1, java.awt.BorderLayout.CENTER);
        jPanel1.add(jTextField1, java.awt.BorderLayout.PAGE_START);

        lblEstado.setText("jLabel1");
        jPanel1.add(lblEstado, java.awt.BorderLayout.PAGE_END);

        jTabbedPane1.addTab("Personajes", jPanel1);

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 521, Short.MAX_VALUE)
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 287, Short.MAX_VALUE)
        );

        jTabbedPane1.addTab("Objetos", jPanel2);

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 521, Short.MAX_VALUE)
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 287, Short.MAX_VALUE)
        );

        jTabbedPane1.addTab("Inventario", jPanel3);

        getContentPane().add(jTabbedPane1, java.awt.BorderLayout.CENTER);

        jMenu1.setText("Archivo");

        itemExportarCSV.setText("Exportar a CSV");
        itemExportarCSV.addActionListener(this::itemExportarCSVActionPerformed);
        jMenu1.add(itemExportarCSV);

        itemSalir.setAccelerator(javax.swing.KeyStroke.getKeyStroke(java.awt.event.KeyEvent.VK_Q, java.awt.event.InputEvent.CTRL_DOWN_MASK));
        itemSalir.setText("Salir");
        itemSalir.addActionListener(this::itemSalirActionPerformed);
        jMenu1.add(itemSalir);

        jMenuBar1.add(jMenu1);

        jMenu2.setText("Edición");

        itemNuevo.setAccelerator(javax.swing.KeyStroke.getKeyStroke(java.awt.event.KeyEvent.VK_N, java.awt.event.InputEvent.CTRL_DOWN_MASK));
        itemNuevo.setText("Nuevo");
        itemNuevo.addActionListener(this::itemNuevoActionPerformed);
        jMenu2.add(itemNuevo);

        itemEditar.setAccelerator(javax.swing.KeyStroke.getKeyStroke(java.awt.event.KeyEvent.VK_E, java.awt.event.InputEvent.CTRL_DOWN_MASK));
        itemEditar.setText("Editar");
        itemEditar.addActionListener(this::itemEditarActionPerformed);
        jMenu2.add(itemEditar);

        itemEliminar.setAccelerator(javax.swing.KeyStroke.getKeyStroke(java.awt.event.KeyEvent.VK_DELETE, 0));
        itemEliminar.setText("Eliminar");
        itemEliminar.addActionListener(this::itemEliminarActionPerformed);
        jMenu2.add(itemEliminar);

        itemCatalogos.setText("Catálogos");
        itemCatalogos.addActionListener(this::itemCatalogosActionPerformed);
        jMenu2.add(itemCatalogos);

        jMenuBar1.add(jMenu2);

        jMenu3.setText("Ver");

        itemTemaOscuro.setText("Tema oscuro");
        itemTemaOscuro.addActionListener(this::itemTemaOscuroActionPerformed);
        jMenu3.add(itemTemaOscuro);

        itemFicha.setText("Ver ficha");
        itemFicha.addActionListener(this::itemFichaActionPerformed);
        jMenu3.add(itemFicha);

        jMenuBar1.add(jMenu3);

        jMenu4.setText("Ayuda");
        jMenu4.setToolTipText("");

        itemAcercaDe.setText("Acerca de");
        itemAcercaDe.addActionListener(this::itemAcercaDeActionPerformed);
        jMenu4.add(itemAcercaDe);

        jMenuBar1.add(jMenu4);

        setJMenuBar(jMenuBar1);

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void itemSalirActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_itemSalirActionPerformed
        System.exit(0);
    }//GEN-LAST:event_itemSalirActionPerformed

    private void itemTemaOscuroActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_itemTemaOscuroActionPerformed
        if (itemTemaOscuro.isSelected()) {
            FlatDarkLaf.setup();
        } else {
            FlatLightLaf.setup();
        }
        SwingUtilities.updateComponentTreeUI(this);
    }//GEN-LAST:event_itemTemaOscuroActionPerformed

    private void itemAcercaDeActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_itemAcercaDeActionPerformed
        JOptionPane.showMessageDialog(this, "HeroForge 1.0\nHugo López Martínez e Ilyes Ben Jaber", "Acerca de", JOptionPane.INFORMATION_MESSAGE);
    }//GEN-LAST:event_itemAcercaDeActionPerformed

    private void itemNuevoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_itemNuevoActionPerformed
        if (jTabbedPane1.getSelectedIndex() == 1) {
            panelObjetos.nuevo();
            return;
        }
        if (jTabbedPane1.getSelectedIndex() == 2) {
            panelInventario.nuevo();
            return;
        }
        PersonajeDialogo dialogo = new PersonajeDialogo(this, true);
        dialogo.setVisible(true);
        if (dialogo.isGuardado()) {
            modelo.buscar(jTextField1.getText());
        }
    }//GEN-LAST:event_itemNuevoActionPerformed

    private void itemEditarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_itemEditarActionPerformed
        if (jTabbedPane1.getSelectedIndex() == 1) {
            panelObjetos.editar();
            return;
        }
        if (jTabbedPane1.getSelectedIndex() == 2) {
            panelInventario.editar();
            return;
        }
        int fila = jTable1.getSelectedRow();
        if (fila < 0) {
            JOptionPane.showMessageDialog(this, "Selecciona un personaje", "Aviso", JOptionPane.WARNING_MESSAGE);
            return;
        }
        Personaje p = modelo.getPersonaje(jTable1.convertRowIndexToModel(fila));
        PersonajeDialogo dialogo = new PersonajeDialogo(this, true);
        dialogo.setPersonaje(p);
        dialogo.setVisible(true);
        if (dialogo.isGuardado()) {
            modelo.buscar(jTextField1.getText());
        }
    }//GEN-LAST:event_itemEditarActionPerformed

    private void itemEliminarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_itemEliminarActionPerformed
        if (jTabbedPane1.getSelectedIndex() == 1) {
            panelObjetos.eliminar();
            return;
        }
        if (jTabbedPane1.getSelectedIndex() == 2) {
            panelInventario.eliminar();
            return;
        }
        int fila = jTable1.getSelectedRow();
        if (fila < 0) {
            JOptionPane.showMessageDialog(this, "Selecciona un personaje", "Aviso", JOptionPane.WARNING_MESSAGE);
            return;
        }
        Personaje p = modelo.getPersonaje(jTable1.convertRowIndexToModel(fila));
        int respuesta = JOptionPane.showConfirmDialog(this, "¿Eliminar a " + p.getNombre() + "?", "Confirmar", JOptionPane.YES_NO_OPTION);
        if (respuesta == JOptionPane.YES_OPTION) {
            if (new PersonajeDAO().eliminar(p.getId())) {
                modelo.buscar(jTextField1.getText());
            } else {
                JOptionPane.showMessageDialog(this, "No se ha podido eliminar", "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }//GEN-LAST:event_itemEliminarActionPerformed

    private void popEditarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_popEditarActionPerformed
        itemEditar.doClick();
    }//GEN-LAST:event_popEditarActionPerformed

    private void popEliminarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_popEliminarActionPerformed
        itemEliminar.doClick();
    }//GEN-LAST:event_popEliminarActionPerformed

    private void itemExportarCSVActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_itemExportarCSVActionPerformed
        JFileChooser fc = new JFileChooser();
        fc.setFileFilter(new FileNameExtensionFilter("Archivos CSV", "csv"));
        if (fc.showSaveDialog(this) != JFileChooser.APPROVE_OPTION) {
            return;
        }
        File fichero = fc.getSelectedFile();
        if (!fichero.getName().toLowerCase().endsWith(".csv")) {
            fichero = new File(fichero.getAbsolutePath() + ".csv");
        }

        javax.swing.JTable tabla = tablaActiva();
        StringBuilder sb = new StringBuilder();
        sb.append("\uFEFF");
        for (int c = 0; c < tabla.getColumnCount(); c++) {
            if (c > 0) {
                sb.append(";");
            }
            sb.append(tabla.getColumnName(c));
        }
        sb.append("\n");
        for (int f = 0; f < tabla.getRowCount(); f++) {
            for (int c = 0; c < tabla.getColumnCount(); c++) {
                if (c > 0) {
                    sb.append(";");
                }
                sb.append(String.valueOf(tabla.getValueAt(f, c)).replace(";", ","));
            }
            sb.append("\n");
        }

        final File destino = fichero;
        final String texto = sb.toString();
        new SwingWorker<Void, Void>() {
            @Override
            protected Void doInBackground() throws Exception {
                Files.writeString(destino.toPath(), texto, StandardCharsets.UTF_8);
                return null;
            }

            @Override
            protected void done() {
                try {
                    get();
                    JOptionPane.showMessageDialog(VentanaPrincipal.this, "Exportado correctamente");
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(VentanaPrincipal.this, "No se ha podido exportar", "Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        }.execute();
    }//GEN-LAST:event_itemExportarCSVActionPerformed

    private javax.swing.JTable tablaActiva() {
        if (jTabbedPane1.getSelectedIndex() == 0) {
            return jTable1;
        }
        return buscarTabla((java.awt.Container) jTabbedPane1.getSelectedComponent());
    }

    private javax.swing.JTable buscarTabla(java.awt.Container contenedor) {
        for (java.awt.Component c : contenedor.getComponents()) {
            if (c instanceof javax.swing.JTable) {
                return (javax.swing.JTable) c;
            }
            if (c instanceof java.awt.Container) {
                javax.swing.JTable t = buscarTabla((java.awt.Container) c);
                if (t != null) {
                    return t;
                }
            }
        }
        return null;
    }
    private void itemCatalogosActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_itemCatalogosActionPerformed
        CatalogosDialogo dialogo = new CatalogosDialogo(this, true);
        dialogo.setVisible(true);
        modelo.buscar(jTextField1.getText());
        panelObjetos.cargar();
        panelInventario.cargar();
    }//GEN-LAST:event_itemCatalogosActionPerformed

    private void itemFichaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_itemFichaActionPerformed
        int fila = jTable1.getSelectedRow();
        if (fila < 0) {
            JOptionPane.showMessageDialog(this, "Selecciona un personaje");
            return;
        }
        Personaje p = modelo.getPersonaje(jTable1.convertRowIndexToModel(fila));
        FichaDialogo ficha = new FichaDialogo(this, true);
        ficha.setPersonaje(p);
        ficha.setVisible(true);
    }//GEN-LAST:event_itemFichaActionPerformed

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ReflectiveOperationException | javax.swing.UnsupportedLookAndFeelException ex) {
            logger.log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(() -> new VentanaPrincipal().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JMenuItem itemAcercaDe;
    private javax.swing.JMenuItem itemCatalogos;
    private javax.swing.JMenuItem itemEditar;
    private javax.swing.JMenuItem itemEliminar;
    private javax.swing.JMenuItem itemExportarCSV;
    private javax.swing.JMenuItem itemFicha;
    private javax.swing.JMenuItem itemNuevo;
    private javax.swing.JMenuItem itemSalir;
    private javax.swing.JCheckBoxMenuItem itemTemaOscuro;
    private javax.swing.JMenu jMenu1;
    private javax.swing.JMenu jMenu2;
    private javax.swing.JMenu jMenu3;
    private javax.swing.JMenu jMenu4;
    private javax.swing.JMenuBar jMenuBar1;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTabbedPane jTabbedPane1;
    private javax.swing.JTable jTable1;
    private javax.swing.JTextField jTextField1;
    private javax.swing.JLabel lblEstado;
    private javax.swing.JMenuItem popEditar;
    private javax.swing.JMenuItem popEliminar;
    private javax.swing.JPopupMenu popupTabla;
    // End of variables declaration//GEN-END:variables
}
