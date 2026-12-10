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
public class ObjetoDialogo extends JDialog {

    private final JTextField txtNombre = new JTextField(20);
    private final JComboBox<String> cbTipo = new JComboBox<>(new String[]{"Arma", "Armadura", "Poción", "Amuleto"});
    private final JComboBox<Rareza> cbRareza = new JComboBox<>();
    private final JTextField txtPeso = new JTextField();
    private final JSpinner spFuerza = new JSpinner(new SpinnerNumberModel(0, -20, 20, 1));
    private final JSpinner spAgilidad = new JSpinner(new SpinnerNumberModel(0, -20, 20, 1));
    private final JSpinner spInteligencia = new JSpinner(new SpinnerNumberModel(0, -20, 20, 1));
    private final JLabel lblError = new JLabel(" ");

    private Objeto objeto;
    private boolean guardado = false;

    public ObjetoDialogo(Frame parent, boolean modal) {
        super(parent, "Nuevo objeto", modal);
        cargarRarezas();
        construirVentana();
        pack();
        setLocationRelativeTo(parent);
    }

    private void cargarRarezas() {
        cbRareza.removeAllItems();
        for (Rareza r : new RarezaDAO().listar()) {
            cbRareza.addItem(r);
        }
    }

    private void construirVentana() {
        JPanel campos = new JPanel(new GridLayout(0, 2, 8, 8));
        campos.add(new JLabel("Nombre:"));
        campos.add(txtNombre);
        campos.add(new JLabel("Tipo:"));
        campos.add(cbTipo);
        campos.add(new JLabel("Rareza:"));
        campos.add(cbRareza);
        campos.add(new JLabel("Peso (kg):"));
        campos.add(txtPeso);
        campos.add(new JLabel("Bonus fuerza:"));
        campos.add(spFuerza);
        campos.add(new JLabel("Bonus agilidad:"));
        campos.add(spAgilidad);
        campos.add(new JLabel("Bonus inteligencia:"));
        campos.add(spInteligencia);

        lblError.setForeground(Color.RED);

        JButton btnGuardar = new JButton("Guardar");
        JButton btnCancelar = new JButton("Cancelar");
        btnGuardar.addActionListener(e -> guardar());
        btnCancelar.addActionListener(e -> dispose());

        JPanel botones = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        botones.add(btnCancelar);
        botones.add(btnGuardar);

        JPanel abajo = new JPanel(new BorderLayout());
        abajo.add(lblError, BorderLayout.NORTH);
        abajo.add(botones, BorderLayout.SOUTH);

        JPanel contenido = new JPanel(new BorderLayout(8, 8));
        contenido.setBorder(BorderFactory.createEmptyBorder(12, 12, 12, 12));
        contenido.add(campos, BorderLayout.CENTER);
        contenido.add(abajo, BorderLayout.SOUTH);
        setContentPane(contenido);
        getRootPane().setDefaultButton(btnGuardar);
    }

    public void setObjeto(Objeto o) {
        objeto = o;
        setTitle("Editar objeto");
        txtNombre.setText(o.getNombre());
        cbTipo.setSelectedItem(o.getTipo());
        for (int i = 0; i < cbRareza.getItemCount(); i++) {
            if (cbRareza.getItemAt(i).getId() == o.getRarezaId()) {
                cbRareza.setSelectedIndex(i);
            }
        }
        txtPeso.setText(String.valueOf(o.getPeso()));
        spFuerza.setValue(o.getBonusFuerza());
        spAgilidad.setValue(o.getBonusAgilidad());
        spInteligencia.setValue(o.getBonusInteligencia());
    }

    public boolean isGuardado() {
        return guardado;
    }

    private void guardar() {
        String nombre = txtNombre.getText().trim();
        if (nombre.isEmpty()) {
            mostrarError("El nombre es obligatorio.", txtNombre);
            return;
        }
        if (cbRareza.getSelectedItem() == null) {
            mostrarError("Elige una rareza.", cbRareza);
            return;
        }
        double peso;
        try {
            peso = Double.parseDouble(txtPeso.getText().trim().replace(',', '.'));
        } catch (NumberFormatException ex) {
            mostrarError("El peso tiene que ser un número, por ejemplo 2.5", txtPeso);
            return;
        }
        if (peso < 0) {
            mostrarError("El peso no puede ser negativo.", txtPeso);
            return;
        }

        boolean nuevo = (objeto == null);
        Objeto o = nuevo ? new Objeto() : objeto;
        o.setNombre(nombre);
        o.setTipo((String) cbTipo.getSelectedItem());
        o.setRarezaId(((Rareza) cbRareza.getSelectedItem()).getId());
        o.setPeso(peso);
        o.setBonusFuerza((Integer) spFuerza.getValue());
        o.setBonusAgilidad((Integer) spAgilidad.getValue());
        o.setBonusInteligencia((Integer) spInteligencia.getValue());

        ObjetoDAO dao = new ObjetoDAO();
        boolean ok = nuevo ? dao.insertar(o) != -1 : dao.actualizar(o);
        if (!ok) {
            mostrarError("No se ha podido guardar. ¿Ya existe un objeto con ese nombre?", txtNombre);
            return;
        }
        guardado = true;
        dispose();
    }

    private void mostrarError(String mensaje, JComponent campo) {
        lblError.setText(mensaje);
        campo.requestFocusInWindow();
    }

}
