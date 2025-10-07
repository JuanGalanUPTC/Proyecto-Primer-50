package control;

import model.Usuario;
import model.Vehiculo;
import persistence.Persistence;

import java.util.ArrayList;
import java.util.List;
 
public class AppController {
    private List<Usuario> usuarios;
    private List<Vehiculo> vehiculos;

    public static final String DEFAULT_JSON_USUARIOS = "src\\persistence\\usuariosRegistrados.json";
    public static final String DEFAULT_JSON_VEHICULOS = "src\\persistence\\vehiculosRegistrados.json";
    public static final String DEFAULT_CSV_USUARIOS = "src\\persistence\\usuarios.csv";
    public static final String DEFAULT_CSV_VEHICULOS = "src\\persistence\\vehiculos.csv";
    public static final String DEFAULT_XML_USUARIOS = "src\\persistence\\usuarios.xml";
    public static final String DEFAULT_XML_VEHICULOS = "src\\persistence\\vehiculos.xml";
    public static final String DEFAULT_TXT_USUARIOS = "src\\persistence\\usuarios.txt";
    public static final String DEFAULT_TXT_VEHICULOS = "src\\persistence\\vehiculos.txt";

    public AppController() {
        usuarios = Persistence.cargarUsuariosJSON(DEFAULT_JSON_USUARIOS);
        vehiculos = Persistence.cargarVehiculosJSON(DEFAULT_JSON_VEHICULOS);
        if (usuarios == null) usuarios = new ArrayList<>();
        if (vehiculos == null) vehiculos = new ArrayList<>();
    }

    public Usuario validarLogin(String codigo, String contrasena) {
    for (Usuario u : usuarios) {
        String userCode = u.getCodigo();
        String userPass = u.getContrasena();

        if (userCode != null && userCode.equalsIgnoreCase(codigo)
                && userPass != null && userPass.equals(contrasena)) {
            return u;
        }
    }
        return null;
    }


    public List<Usuario> getUsuarios() {
        return usuarios;
    }

    public void agregarUsuario(Usuario u) {
        usuarios.add(u);
        Persistence.guardarUsuariosJSON(usuarios, DEFAULT_JSON_USUARIOS);
    }

    public void eliminarUsuario(String codigo) {
        usuarios.removeIf(u -> u.getCodigo().equalsIgnoreCase(codigo));
        Persistence.guardarUsuariosJSON(usuarios, DEFAULT_JSON_USUARIOS);
    }

    public List<Vehiculo> getVehiculos() {
        return vehiculos;
    }

    public void agregarVehiculo(Vehiculo v) {
        boolean existe = usuarios.stream()
                .anyMatch(u -> u.getCodigo().equalsIgnoreCase(v.getCodigoUsuario()));
        if (!existe) {
            throw new IllegalArgumentException("El código de usuario no existe.");
        }
        vehiculos.add(v);
        Persistence.guardarVehiculosJSON(vehiculos, DEFAULT_JSON_VEHICULOS);
    }

    public void eliminarVehiculo(String placa) {
        vehiculos.removeIf(v -> v.getPlaca().equalsIgnoreCase(placa));
        Persistence.guardarVehiculosJSON(vehiculos, DEFAULT_JSON_VEHICULOS);
    }

    public void cargarUsuariosDesdeJSON(String filePath) {
        List<Usuario> loaded = Persistence.cargarUsuariosJSON(filePath);
        usuarios.clear();
        usuarios.addAll(loaded);
        Persistence.guardarUsuariosJSON(usuarios, DEFAULT_JSON_USUARIOS);
    }

    public void cargarVehiculosDesdeJSON(String filePath) {
        List<Vehiculo> loaded = Persistence.cargarVehiculosJSON(filePath);
        vehiculos.clear();
        vehiculos.addAll(loaded);
        Persistence.guardarVehiculosJSON(vehiculos, DEFAULT_JSON_VEHICULOS);
    }

    public void cargarUsuariosDesdeCSV(String filePath) {
        List<Usuario> loaded = Persistence.cargarUsuariosCSV(filePath);
        usuarios.clear();
        usuarios.addAll(loaded);
        Persistence.guardarUsuariosJSON(usuarios, DEFAULT_JSON_USUARIOS);
    }

    public void cargarVehiculosDesdeCSV(String filePath) {
        List<Vehiculo> loaded = Persistence.cargarVehiculosCSV(filePath);
        vehiculos.clear();
        vehiculos.addAll(loaded);
        Persistence.guardarVehiculosJSON(vehiculos, DEFAULT_JSON_VEHICULOS);
    }

    public void cargarUsuariosDesdeXML(String filePath) {
        List<Usuario> loaded = Persistence.cargarUsuariosXML(filePath);
        usuarios.clear();
        usuarios.addAll(loaded);
        Persistence.guardarUsuariosJSON(usuarios, DEFAULT_JSON_USUARIOS);
    }

    public void cargarVehiculosDesdeXML(String filePath) {
        List<Vehiculo> loaded = Persistence.cargarVehiculosXML(filePath);
        vehiculos.clear();
        vehiculos.addAll(loaded);
        Persistence.guardarVehiculosJSON(vehiculos, DEFAULT_JSON_VEHICULOS);
    }

    public List<String> cargarPlano(String filePath) {
        return Persistence.cargarPlano(filePath);
    }

    public void exportarUsuariosAJSON(String filePath) {
        Persistence.guardarUsuariosJSON(usuarios, filePath);
    }

    public void exportarVehiculosAJSON(String filePath) {
        Persistence.guardarVehiculosJSON(vehiculos, filePath);
    }

    public void exportarUsuariosACSV(String filePath) {
        Persistence.exportarUsuariosCSV(usuarios, filePath);
    }

    public void exportarVehiculosACSV(String filePath) {
        Persistence.exportarVehiculosCSV(vehiculos, filePath);
    }

    public void exportarUsuariosAXML(String filePath) {
        Persistence.exportarUsuariosXML(usuarios, filePath);
    }

    public void exportarVehiculosAXML(String filePath) {
        Persistence.exportarVehiculosXML(vehiculos, filePath);
    }

    public void exportarUsuariosAPlano(String filePath) {
        Persistence.exportarPlano(usuarios, filePath);
    }

    public void exportarVehiculosAPlano(String filePath) {
        Persistence.exportarPlano(vehiculos, filePath);
    }

}
