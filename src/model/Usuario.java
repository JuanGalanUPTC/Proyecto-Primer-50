package model;
import java.io.Serializable;

public class Usuario implements Serializable {
    private static final long serialVersionUID = 1L;
    private String nombre;
    private String codigo; 
    private String tipo;     
    private String clase;
    private String contrasena; 

    public Usuario(String nombre, String codigo, String tipo, String clase, String contrasena) {
        this.nombre = nombre;
        this.codigo = codigo;
        this.tipo = tipo;
        this.clase = clase;
        this.contrasena = contrasena;
    }

    public Usuario(String nombre, String codigo, String tipo, String clase) {
        this(nombre, codigo, tipo, clase, "");
    }

    public String getNombre() { 
        return nombre; }
    public void setNombre(String nombre) { 
        this.nombre = nombre; }

    public String getCodigo() { 
        return codigo; }
    public void setCodigo(String codigo) { 
        this.codigo = codigo; }

    public String getTipo() { 
        return tipo; }
    public void setTipo(String tipo) { 
        this.tipo = tipo; }

    public String getClase() { 
        return clase; }
    public void setClase(String clase) { 
        this.clase = clase; }

    public String getContrasena() { 
        return contrasena; }
    public void setContrasena(String contrasena) { 
        this.contrasena = contrasena; }

    @Override
    public String toString() {
        return codigo + " - " + nombre + " (" + tipo + ")";
    }
}
