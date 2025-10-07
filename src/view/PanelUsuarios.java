package view;

import control.AppController;
import model.Usuario;

import javax.swing.*;
import java.awt.*;


 
public class PanelUsuarios extends JPanel {
    private AppController controller;
    private JTextField txtNombre, txtCodigo, txtTipo, txtClase;
    private JTextArea txtLista;
    private JButton btnAgregar, btnEliminar, btnExportar, btnExportarXML, btnExportarJSON, btnExportarPlano;

    public PanelUsuarios(AppController controller) {
        this.controller = controller;
        setLayout(new BorderLayout());
        setBackground(Color.WHITE);

        JPanel form = new JPanel(new GridLayout(7, 2, 5, 5));
        form.setBorder(BorderFactory.createTitledBorder("Registrar Usuario"));

        txtNombre = new JTextField();
        txtCodigo = new JTextField();
        txtTipo = new JTextField();
        txtClase = new JTextField();

        form.add(new JLabel("Nombre:")); form.add(txtNombre);
        form.add(new JLabel("Código:")); form.add(txtCodigo);
        form.add(new JLabel("Tipo (Estudiante/Profesor/Empleado):")); form.add(txtTipo);
        form.add(new JLabel("Departamento")); form.add(txtClase);

        btnAgregar = new JButton("Agregar");
        btnEliminar = new JButton("Eliminar");
        btnExportar = new JButton("Exportar CSV");
        btnExportarXML = new JButton("Exportar XML");
        btnExportarJSON = new JButton("Exportar JSON");
        btnExportarPlano = new JButton("Exportar Plano");

        form.add(btnAgregar); form.add(btnEliminar);
        form.add(btnExportar); form.add(btnExportarXML);
        form.add(btnExportarJSON); form.add(btnExportarPlano);

        add(form, BorderLayout.NORTH);

        txtLista = new JTextArea();
        txtLista.setEditable(false);
        add(new JScrollPane(txtLista), BorderLayout.CENTER);

        btnAgregar.addActionListener(e -> {
            if (validarCampos()) {
                controller.agregarUsuario(new Usuario(txtNombre.getText().trim(),
                        txtCodigo.getText().trim(),
                        txtTipo.getText().trim(),
                        txtClase.getText().trim()));
                actualizarListaDesdeControlador();
                limpiarCampos();
            } else {
                JOptionPane.showMessageDialog(this, "Complete todos los campos.");
            }
        });

        btnEliminar.addActionListener(e -> {
            String codigo = JOptionPane.showInputDialog(this, "Código del usuario a eliminar:");
            if (codigo != null && !codigo.isBlank()) {
                controller.eliminarUsuario(codigo.trim());
                actualizarListaDesdeControlador();
            }
        });

        btnExportar.addActionListener(e -> {
            JFileChooser chooser = new JFileChooser();
            chooser.setDialogTitle("Guardar CSV de usuarios");
            int res = chooser.showSaveDialog(this);
            if (res == JFileChooser.APPROVE_OPTION) {
                controller.exportarUsuariosACSV(chooser.getSelectedFile().getAbsolutePath());
                JOptionPane.showMessageDialog(this, "CSV exportado.");
            }
        });

        btnExportarXML.addActionListener(e -> {
            JFileChooser chooser = new JFileChooser();
            chooser.setDialogTitle("Guardar XML de usuarios");
            int res = chooser.showSaveDialog(this);
            if (res == JFileChooser.APPROVE_OPTION) {
                controller.exportarUsuariosAXML(chooser.getSelectedFile().getAbsolutePath());
                JOptionPane.showMessageDialog(this, "XML exportado.");
            }
        });

        btnExportarJSON.addActionListener(e -> {
            JFileChooser chooser = new JFileChooser();
            chooser.setDialogTitle("Guardar JSON de usuarios");
            int res = chooser.showSaveDialog(this);
            if (res == JFileChooser.APPROVE_OPTION) {
                controller.exportarUsuariosAJSON(chooser.getSelectedFile().getAbsolutePath());
                JOptionPane.showMessageDialog(this, "JSON exportado.");
            }
        });

        btnExportarPlano.addActionListener(e -> {
            JFileChooser chooser = new JFileChooser();
            chooser.setDialogTitle("Guardar Plano de usuarios");
            int res = chooser.showSaveDialog(this);
            if (res == JFileChooser.APPROVE_OPTION) {
                controller.exportarUsuariosAPlano(chooser.getSelectedFile().getAbsolutePath());
                JOptionPane.showMessageDialog(this, "Archivo plano exportado.");
            }
        });

        actualizarListaDesdeControlador();
    }

    public void actualizarListaDesdeControlador() {
        txtLista.setText("");
        for (Usuario u : controller.getUsuarios()) {
            txtLista.append(u.toString() + "\n");
        }
    }

    private boolean validarCampos() {
        return !txtNombre.getText().isBlank() &&
               !txtCodigo.getText().isBlank() &&
               !txtTipo.getText().isBlank() &&
               !txtClase.getText().isBlank();
    }

    private void limpiarCampos() {
        txtNombre.setText("");
        txtCodigo.setText("");
        txtTipo.setText("");
        txtClase.setText("");
    }
}
