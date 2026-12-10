/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package es.izquierdofp.heroforge.vista;

import es.izquierdofp.heroforge.datos.*;
import es.izquierdofp.heroforge.modelo.*;
import java.awt.*;
import javax.swing.*;

/**
 *
 * @author BOSS
 */
public class InventarioDialogo extends JDialog {

    private final JComboBox<Personaje> cbPersonaje = new JComboBox<>();
    private final JComboBox<Objeto> cbObjeto = new JComboBox<>();
    private final JSpinner spCantidad = new JSpinner(new SpinnerNumberModel(1, 1, 999, 1));
    private final JCheckBox chkEquipado = new JCheckBox("Equipado");
    private final JProgressBar barraPeso = new JProgressBar();

    private Inventario inventario;
    private boolean guardado = false;

    public InventarioDialogo(Frame parent, boolean modal) {
        super(parent, "Nuevo objeto en el inventario", modal);
        cargarCombos();
        construirVentana();
        actualizarBarra();
        pack();
        setLocationRelativeTo(parent);
    }

    private void cargarCombos() {
        for (Personaje p : new PersonajeDAO().listar()) {
            cbPersonaje.addItem(p);
        }
        for (Objeto o : new ObjetoDAO().listar()) {
            cbObjeto.addItem(o);
        }
        mostrarNombre(cbPersonaje);
        mostrarNombre(cbObjeto);
    }

    private void mostrarNombre(JComboBox<?> combo) {
        combo.setRenderer(new DefaultListCellRenderer() {
            @Override
            public Component getListCellRendererComponent(JList<?> lista, Object valor, int indice,
                    boolean seleccionado, boolean foco) {
                super.getListCellRendererComponent(lista, valor, indice, seleccionado, foco);
                if (valor instanceof Personaje) {
                    setText(((Personaje) valor).getNombre());
                } else if (valor instanceof Objeto) {
                    Objeto o = (Objeto) valor;
                    setText(o.getNombre() + " (" + o.getPeso() + " kg)");
                }
                return this;
            }
        });
    }

    private void construirVentana() {
        JPanel campos = new JPanel(new GridLayout(0, 2, 8, 8));
        campos.add(new JLabel("Personaje:"));
        campos.add(cbPersonaje);
        campos.add(new JLabel("Objeto:"));
        campos.add(cbObjeto);
        campos.add(new JLabel("Cantidad:"));
        campos.add(spCantidad);
        campos.add(new JLabel(""));
        campos.add(chkEquipado);
        campos.add(new JLabel("Peso que llevará:"));
        campos.add(barraPeso);

        barraPeso.setStringPainted(true);
        cbPersonaje.addActionListener(e -> actualizarBarra());
        cbObjeto.addActionListener(e -> actualizarBarra());
        spCantidad.addChangeListener(e -> actualizarBarra());

        JButton btnGuardar = new JButton("Guardar");
        JButton btnCancelar = new JButton("Cancelar");
        btnGuardar.addActionListener(e -> guardar());
        btnCancelar.addActionListener(e -> dispose());

        JPanel botones = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        botones.add(btnCancelar);
        botones.add(btnGuardar);

        JPanel contenido = new JPanel(new BorderLayout(8, 8));
        contenido.setBorder(BorderFactory.createEmptyBorder(12, 12, 12, 12));
        contenido.add(campos, BorderLayout.CENTER);
        contenido.add(botones, BorderLayout.SOUTH);
        setContentPane(contenido);
        getRootPane().setDefaultButton(btnGuardar);
    }

    private void actualizarBarra() {
        Personaje p = (Personaje) cbPersonaje.getSelectedItem();
        Objeto o = (Objeto) cbObjeto.getSelectedItem();
        if (p == null || o == null) {
            return;
        }
        int maximo = p.getFuerza() * 5;
        double peso = new EstadisticasDAO().pesoTotal(p.getId());
        if (inventario != null && inventario.getPersonajeId() == p.getId()) {
            Objeto original = new ObjetoDAO().obtener(inventario.getObjetoId());
            if (original != null) {
                peso -= original.getPeso() * inventario.getCantidad();
            }
        }
        peso += o.getPeso() * (Integer) spCantidad.getValue();

        barraPeso.setMaximum(maximo);
        barraPeso.setValue((int) Math.min(Math.ceil(peso), maximo));
        barraPeso.setString(String.format("%.1f / %d kg", peso, maximo));
        barraPeso.setForeground(peso > maximo ? Color.RED : new Color(40, 160, 70));
    }

    public void setInventario(Inventario inv) {
        inventario = inv;
        setTitle("Editar inventario");
        for (int i = 0; i < cbPersonaje.getItemCount(); i++) {
            if (cbPersonaje.getItemAt(i).getId() == inv.getPersonajeId()) {
                cbPersonaje.setSelectedIndex(i);
            }
        }
        for (int i = 0; i < cbObjeto.getItemCount(); i++) {
            if (cbObjeto.getItemAt(i).getId() == inv.getObjetoId()) {
                cbObjeto.setSelectedIndex(i);
            }
        }
        spCantidad.setValue(inv.getCantidad());
        chkEquipado.setSelected(inv.isEquipado());
        actualizarBarra();
    }

    public boolean isGuardado() {
        return guardado;
    }

    private void guardar() {
        Personaje p = (Personaje) cbPersonaje.getSelectedItem();
        Objeto o = (Objeto) cbObjeto.getSelectedItem();
        if (p == null || o == null) {
            JOptionPane.showMessageDialog(this, "Elige un personaje y un objeto.",
                    "Faltan datos", JOptionPane.WARNING_MESSAGE);
            return;
        }

        boolean nuevo = (inventario == null);
        Inventario inv = new Inventario();
        if (!nuevo) {
            inv.setId(inventario.getId());
        }
        inv.setPersonajeId(p.getId());
        inv.setObjetoId(o.getId());
        inv.setCantidad((Integer) spCantidad.getValue());
        inv.setEquipado(chkEquipado.isSelected());

        InventarioDAO dao = new InventarioDAO();
        boolean ok = nuevo ? dao.insertar(inv) != -1 : dao.actualizar(inv);
        if (!ok) {
            JOptionPane.showMessageDialog(this,
                    "No se puede guardar porque:\n"
                    + "- se pasa del peso máximo (fuerza × 5), o\n"
                    + "- ya tiene equipada otra arma u otra armadura, o\n"
                    + "- ese personaje ya lleva ese objeto en el inventario.",
                    "Regla incumplida", JOptionPane.WARNING_MESSAGE);
            return;
        }
        guardado = true;
        dispose();
    }

}
