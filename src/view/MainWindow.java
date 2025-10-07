package view;

import control.AppController;
import model.Usuario;
import model.Vehiculo;


import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.io.File;
import java.util.List;

public class MainWindow extends JFrame {
    private AppController controller;
    private PanelUsuarios panelUsuarios;
    private PanelVehiculos panelVehiculos;

    public MainWindow(AppController controller) {
        this.controller = controller;
        initComponents();

    }

    private void initComponents() {

        setTitle("Gestión de Parqueadero - Universidad");
        setSize(900, 600);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JTabbedPane tabs = new JTabbedPane();
        panelUsuarios = new PanelUsuarios(controller);
        panelVehiculos = new PanelVehiculos(controller);

        tabs.addTab("Usuarios", panelUsuarios);
        tabs.addTab("Vehículos", panelVehiculos);

        add(tabs, BorderLayout.CENTER);

        registrarAtajos();

        setVisible(true);
    }

    private void registrarAtajos() {
        JRootPane root = this.getRootPane();
        InputMap im = root.getInputMap(JComponent.WHEN_IN_FOCUSED_WINDOW);
        ActionMap am = root.getActionMap();

        im.put(KeyStroke.getKeyStroke("control P 1"), "planoUsuarios");
        im.put(KeyStroke.getKeyStroke("control P 2"), "planoVehiculos");

        im.put(KeyStroke.getKeyStroke("control J 1"), "jsonUsuarios");
        im.put(KeyStroke.getKeyStroke("control J 2"), "jsonVehiculos");

        im.put(KeyStroke.getKeyStroke("control X 1"), "xmlUsuarios");
        im.put(KeyStroke.getKeyStroke("control X 2"), "xmlVehiculos");

        im.put(KeyStroke.getKeyStroke("control U 1"), "volcarCSV");

        am.put("planoUsuarios", new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent e) {
                cargarPlano(true);
            }
        });

        am.put("planoVehiculos", new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent e) {
                cargarPlano(false);
            }
        });

        am.put("jsonUsuarios", new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String path = seleccionarArchivoParaCargar("Seleccionar JSON de usuarios", "json");
                if (path != null) {
                    controller.cargarUsuariosDesdeJSON(path);
                    panelUsuarios.actualizarListaDesdeControlador();
                    JOptionPane.showMessageDialog(MainWindow.this, "Usuarios cargados desde JSON.");
                }
            }
        });

        am.put("jsonVehiculos", new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String path = seleccionarArchivoParaCargar("Seleccionar JSON de vehículos", "json");
                if (path != null) {
                    controller.cargarVehiculosDesdeJSON(path);
                    panelVehiculos.actualizarListaDesdeControlador();
                    JOptionPane.showMessageDialog(MainWindow.this, "Vehículos cargados desde JSON.");
                }
            }
        });

        am.put("xmlUsuarios", new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String path = seleccionarArchivoParaCargar("Seleccionar XML de usuarios", "xml");
                if (path != null) {
                    controller.cargarUsuariosDesdeXML(path);
                    panelUsuarios.actualizarListaDesdeControlador();
                    JOptionPane.showMessageDialog(MainWindow.this, "Usuarios cargados desde XML.");
                }
            }
        });

        am.put("xmlVehiculos", new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String path = seleccionarArchivoParaCargar("Seleccionar XML de vehículos", "xml");
                if (path != null) {
                    controller.cargarVehiculosDesdeXML(path);
                    panelVehiculos.actualizarListaDesdeControlador();
                    JOptionPane.showMessageDialog(MainWindow.this, "Vehículos cargados desde XML.");
                }
            }
        });

        am.put("volcarCSV", new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent e) {
                JFileChooser chooser = new JFileChooser();
                chooser.setFileSelectionMode(JFileChooser.DIRECTORIES_ONLY);
                chooser.setDialogTitle("Seleccionar carpeta para volcar CSV");
                int res = chooser.showSaveDialog(MainWindow.this);
                if (res == JFileChooser.APPROVE_OPTION) {
                    File dir = chooser.getSelectedFile();
                    String uFile = new File(dir, AppController.DEFAULT_CSV_USUARIOS).getAbsolutePath();
                    String vFile = new File(dir, AppController.DEFAULT_CSV_VEHICULOS).getAbsolutePath();

                    controller.exportarUsuariosACSV(uFile);
                    controller.exportarVehiculosACSV(vFile);

                    JOptionPane.showMessageDialog(MainWindow.this,
                            "Se exportaron CSV a:\n" + uFile + "\n" + vFile);
                }
            }
        });
    }

    private String seleccionarArchivoParaCargar(String titulo, String extension) {
        JFileChooser chooser = new JFileChooser();
        chooser.setDialogTitle(titulo);
        int res = chooser.showOpenDialog(this);
        if (res == JFileChooser.APPROVE_OPTION) {
            File f = chooser.getSelectedFile();
            return f.getAbsolutePath();
        }
        return null;
    }

    private void cargarPlano(boolean esUsuario) {
        String path = seleccionarArchivoParaCargar(esUsuario ? "Seleccionar archivo plano (usuarios)" : "Seleccionar archivo plano (vehículos)", "txt");
        if (path == null) return;

        List<String> lineas = controller.cargarPlano(path);
        if (esUsuario) {
            controller.getUsuarios().clear();
            for (String linea : lineas) {
                String ln = linea.trim();
                if (ln.isEmpty()) continue;
                if (ln.contains(",")) {
                    String[] parts = ln.split(",");
                    if (parts.length >= 4) {
                        controller.getUsuarios().add(new Usuario(parts[0].trim(), parts[1].trim(), parts[2].trim(), parts[3].trim()));
                    }
                } else if (ln.contains("-") && ln.contains("(") && ln.contains(")")) {
                    try {
                        String codigo = ln.substring(0, ln.indexOf("-")).trim();
                        String nombre = ln.substring(ln.indexOf("-") + 1, ln.indexOf("(")).trim();
                        String tipo = ln.substring(ln.indexOf("(") + 1, ln.indexOf(")")).trim();
                        controller.getUsuarios().add(new Usuario(nombre, codigo, tipo, ""));
                    } catch (Exception ex) {
                    }
                } else {
                    controller.getUsuarios().add(new Usuario(ln, "", "", ""));
                }
            }
            controller.exportarUsuariosAJSON(AppController.DEFAULT_JSON_USUARIOS);
            panelUsuarios.actualizarListaDesdeControlador();
            JOptionPane.showMessageDialog(this, "Usuarios cargados desde archivo plano.");
        } else {
            controller.getVehiculos().clear();
            for (String linea : lineas) {
                String ln = linea.trim();
                if (ln.isEmpty()) continue;
                if (ln.contains(",")) {
                    String[] parts = ln.split(",");
                    if (parts.length >= 5) {
                        controller.getVehiculos().add(new Vehiculo(parts[0].trim(), parts[1].trim(), parts[2].trim(), parts[3].trim(), parts[4].trim()));
                    }
                } else {
                    if (ln.contains("-") && ln.contains("(") && ln.contains(")")) {
                        try {
                            String placa = ln.substring(0, ln.indexOf("-")).trim();
                            String tipo = ln.substring(ln.indexOf("-") + 1, ln.indexOf("(")).trim();
                            String color = ln.substring(ln.indexOf("(") + 1, ln.indexOf(")")).trim();
                            controller.getVehiculos().add(new Vehiculo("", tipo, "", placa, color));
                        } catch (Exception ex) {}
                    } else {
                        controller.getVehiculos().add(new Vehiculo("", "", "", ln, ""));
                    }
                }
            }
            controller.exportarVehiculosAJSON(AppController.DEFAULT_JSON_VEHICULOS);
            panelVehiculos.actualizarListaDesdeControlador();
            JOptionPane.showMessageDialog(this, "Vehículos cargados desde archivo plano.");
        }
    }
}
