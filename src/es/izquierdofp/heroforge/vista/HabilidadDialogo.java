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
public class HabilidadDialogo extends JDialog {
    
    private final JTextField txtNombre = new JTextField(20);
    private final JSpinner spNivel = new JSpinner(new SpinnerNumberModel(1, 1, 5, 1));
    private final JTextArea txtDescripcion = new JTextArea(4, 20);
    private final JLabel lblError = new JLabel(" ");

    private Habilidad habilidad;
    private int personajeId;
    private boolean guardado = false;

    public HabilidadDialogo(Frame parent, boolean modal) {
        super(parent, "Nueva habilidad", modal);
        construirVentana();
        pack();
        setLocationRelativeTo(parent);
    }

    private void construirVentana() {
        JPanel arriba = new JPanel(new GridLayout(0, 2, 8, 8));
        arriba.add(new JLabel("Nombre:"));
        arriba.add(txtNombre);
        arriba.add(new JLabel("Nivel (1-5):"));
        arriba.add(spNivel);

        txtDescripcion.setLineWrap(true);
        txtDescripcion.setWrapStyleWord(true);
        JPanel centro = new JPanel(new BorderLayout(4, 4));
        centro.add(new JLabel("Descripción:"), BorderLayout.NORTH);
        centro.add(new JScrollPane(txtDescripcion), BorderLayout.CENTER);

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
        contenido.add(arriba, BorderLayout.NORTH);
        contenido.add(centro, BorderLayout.CENTER);
        contenido.add(abajo, BorderLayout.SOUTH);
        setContentPane(contenido);
    }

    public void setPersonajeId(int personajeId) {
        this.personajeId = personajeId;
    }

    public void setHabilidad(Habilidad h) {
        habilidad = h;
        personajeId = h.getPersonajeId();
        setTitle("Editar habilidad");
        txtNombre.setText(h.getNombre());
        spNivel.setValue(h.getNivel());
        txtDescripcion.setText(h.getDescripcion());
    }

    public boolean isGuardado() {
        return guardado;
    }

    private void guardar() {
        String nombre = txtNombre.getText().trim();
        if (nombre.isEmpty()) {
            lblError.setText("El nombre es obligatorio.");
            txtNombre.requestFocusInWindow();
            return;
        }

        boolean nueva = (habilidad == null);
        Habilidad h = new Habilidad();
        if (!nueva) {
            h.setId(habilidad.getId());
        }
        h.setPersonajeId(personajeId);
        h.setNombre(nombre);
        h.setNivel((Integer) spNivel.getValue());
        h.setDescripcion(txtDescripcion.getText().trim());

        HabilidadDAO dao = new HabilidadDAO();
        boolean ok = nueva ? dao.insertar(h) != -1 : dao.actualizar(h);
        if (!ok) {
            JOptionPane.showMessageDialog(this,
                    "No se puede guardar porque:\n"
                    + "- el personaje ya tiene tantas habilidades como su nivel, o\n"
                    + "- ya tiene una habilidad con ese nombre.",
                    "Regla incumplida", JOptionPane.WARNING_MESSAGE);
            return;
        }
        guardado = true;
        dispose();
    }
    
}
