package view;

import control.AppController;
import model.Vehiculo;

import javax.swing.*;
import java.awt.*;


public class PanelVehiculos extends JPanel {
    private AppController controller;
    private JTextField txtCodigoUsuario, txtTipo, txtModelo, txtPlaca, txtColor;
    private JTextArea txtLista;
    private JButton btnAgregar, btnEliminar, btnExportarCSV, btnExportarXML, btnExportarJSON, btnExportarPlano;

    public PanelVehiculos(AppController controller) {
        this.controller = controller;
        setLayout(new BorderLayout());
        setBackground(Color.WHITE);

        JPanel form = new JPanel(new GridLayout(8, 2, 5, 5));
        form.setBorder(BorderFactory.createTitledBorder("Registrar Vehículo"));

        txtCodigoUsuario = new JTextField();
        txtTipo = new JTextField();
        txtModelo = new JTextField();
        txtPlaca = new JTextField();
        txtColor = new JTextField();

        form.add(new JLabel("Código Usuario:")); form.add(txtCodigoUsuario);
        form.add(new JLabel("Tipo Vehículo:")); form.add(txtTipo);
        form.add(new JLabel("Modelo:")); form.add(txtModelo);
        form.add(new JLabel("Placa:")); form.add(txtPlaca);
        form.add(new JLabel("Color:")); form.add(txtColor);

        btnAgregar = new JButton("Agregar");
        btnEliminar = new JButton("Eliminar");
        btnExportarCSV = new JButton("Exportar CSV");
        btnExportarXML = new JButton("Exportar XML");
        btnExportarJSON = new JButton("Exportar JSON");
        btnExportarPlano = new JButton("Exportar Plano");

        form.add(btnAgregar); form.add(btnEliminar);
        form.add(btnExportarCSV); form.add(btnExportarXML);
        form.add(btnExportarJSON); form.add(btnExportarPlano);

        add(form, BorderLayout.NORTH);

        txtLista = new JTextArea();
        txtLista.setEditable(false);
        add(new JScrollPane(txtLista), BorderLayout.CENTER);

        btnAgregar.addActionListener(e -> {
            if (validarCampos()) {
                try {
                    controller.agregarVehiculo(new Vehiculo(
                            txtCodigoUsuario.getText().trim(),
                            txtTipo.getText().trim(),
                            txtModelo.getText().trim(),
                            txtPlaca.getText().trim(),
                            txtColor.getText().trim()
                    ));
                    actualizarListaDesdeControlador();
                    limpiarCampos();
                } catch (IllegalArgumentException ex) {
                    JOptionPane.showMessageDialog(this, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
                }
            } else {
                JOptionPane.showMessageDialog(this, "Complete todos los campos.");
            }
        });

        btnEliminar.addActionListener(e -> {
            String placa = JOptionPane.showInputDialog(this, "Placa del vehículo a eliminar:");
            if (placa != null && !placa.isBlank()) {
                controller.eliminarVehiculo(placa.trim());
                actualizarListaDesdeControlador();
            }
        });

        btnExportarCSV.addActionListener(e -> {
            JFileChooser chooser = new JFileChooser();
            chooser.setDialogTitle("Guardar CSV de vehículos");
            int res = chooser.showSaveDialog(this);
            if (res == JFileChooser.APPROVE_OPTION) {
                controller.exportarVehiculosACSV(chooser.getSelectedFile().getAbsolutePath());
                JOptionPane.showMessageDialog(this, "CSV exportado.");
            }
        });

        btnExportarXML.addActionListener(e -> {
            JFileChooser chooser = new JFileChooser();
            chooser.setDialogTitle("Guardar XML de vehículos");
            int res = chooser.showSaveDialog(this);
            if (res == JFileChooser.APPROVE_OPTION) {
                controller.exportarVehiculosAXML(chooser.getSelectedFile().getAbsolutePath());
                JOptionPane.showMessageDialog(this, "XML exportado.");
            }
        });

        btnExportarJSON.addActionListener(e -> {
            JFileChooser chooser = new JFileChooser();
            chooser.setDialogTitle("Guardar JSON de vehículos");
            int res = chooser.showSaveDialog(this);
            if (res == JFileChooser.APPROVE_OPTION) {
                controller.exportarVehiculosAJSON(chooser.getSelectedFile().getAbsolutePath());
                JOptionPane.showMessageDialog(this, "JSON exportado.");
            }
        });

        btnExportarPlano.addActionListener(e -> {
            JFileChooser chooser = new JFileChooser();
            chooser.setDialogTitle("Guardar Plano de vehículos");
            int res = chooser.showSaveDialog(this);
            if (res == JFileChooser.APPROVE_OPTION) {
                controller.exportarVehiculosAPlano(chooser.getSelectedFile().getAbsolutePath());
                JOptionPane.showMessageDialog(this, "Archivo plano exportado.");
            }
        });

        actualizarListaDesdeControlador();
    }

    public void actualizarListaDesdeControlador() {
        txtLista.setText("");
        for (Vehiculo v : controller.getVehiculos()) {
            txtLista.append(v.toString() + "\n");
        }
    }

    private boolean validarCampos() {
        return !txtCodigoUsuario.getText().isBlank()
                && !txtTipo.getText().isBlank()
                && !txtModelo.getText().isBlank()
                && !txtPlaca.getText().isBlank()
                && !txtColor.getText().isBlank();
    }

    private void limpiarCampos() {
        txtCodigoUsuario.setText("");
        txtTipo.setText("");
        txtModelo.setText("");
        txtPlaca.setText("");
        txtColor.setText("");
    }
}
