package model;
import java.io.Serializable;

public class Vehiculo implements Serializable {
    private static final long serialVersionUID = 1L;
    private String codigoUsuario; 
    private String tipoVehiculo;  
    private String modelo;
    private String placa;
    private String color;

    public Vehiculo(String codigoUsuario, String tipoVehiculo, String modelo, String placa, String color) {
        this.codigoUsuario = codigoUsuario;
        this.tipoVehiculo = tipoVehiculo;
        this.modelo = modelo;
        this.placa = placa;
        this.color = color;
    }

    public String getCodigoUsuario() { return codigoUsuario; }
    public void setCodigoUsuario(String codigoUsuario) { this.codigoUsuario = codigoUsuario; }

    public String getTipoVehiculo() { return tipoVehiculo; }
    public void setTipoVehiculo(String tipoVehiculo) { this.tipoVehiculo = tipoVehiculo; }

    public String getModelo() { return modelo; }
    public void setModelo(String modelo) { this.modelo = modelo; }

    public String getPlaca() { return placa; }
    public void setPlaca(String placa) { this.placa = placa; }

    public String getColor() { return color; }
    public void setColor(String color) { this.color = color; }

    @Override
    public String toString() {
        return placa + " - " + tipoVehiculo + " (" + color + ")";
    }
}
