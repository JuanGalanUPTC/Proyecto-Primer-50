package persistence;

import model.Usuario;
import model.Vehiculo;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import org.w3c.dom.*;
import javax.xml.parsers.*;
import javax.xml.transform.*;
import javax.xml.transform.dom.DOMSource;
import javax.xml.transform.stream.StreamResult;
import java.io.*;
import java.lang.reflect.Type;
import java.util.*;

public class Persistence {
    private static final Gson gson = new Gson();

    //JSON
    public static void guardarUsuariosJSON(List<Usuario> usuarios, String fileName) {
        guardarJSON(usuarios, fileName);
    }

    public static void guardarVehiculosJSON(List<Vehiculo> vehiculos, String fileName) {
        guardarJSON(vehiculos, fileName);
    }

    public static List<Usuario> cargarUsuariosJSON(String fileName) {
        return cargarJSON(fileName, new TypeToken<ArrayList<Usuario>>() {}.getType());
    }

    public static List<Vehiculo> cargarVehiculosJSON(String fileName) {
        return cargarJSON(fileName, new TypeToken<ArrayList<Vehiculo>>() {}.getType());
    }

    private static <T> void guardarJSON(List<T> lista, String fileName) {
        try (Writer writer = new FileWriter(fileName)) {
            gson.toJson(lista, writer);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private static <T> List<T> cargarJSON(String fileName, Type type) {
        try (Reader reader = new FileReader(fileName)) {
            List<T> list = gson.fromJson(reader, type);
            return (list != null) ? list : new ArrayList<>();
        } catch (IOException e) {
            return new ArrayList<>();
        }
    }

    //PLANO
    public static void exportarPlano(List<?> lista, String fileName) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(fileName))) {
            for (Object obj : lista) {
                writer.write(obj.toString());
                writer.newLine();
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static List<String> cargarPlano(String fileName) {
        List<String> lineas = new ArrayList<>();
        try (BufferedReader reader = new BufferedReader(new FileReader(fileName))) {
            String line;
            while ((line = reader.readLine()) != null) {
                lineas.add(line);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return lineas;
    }

    //CSV
    public static void exportarUsuariosCSV(List<Usuario> usuarios, String fileName) {
        try (PrintWriter writer = new PrintWriter(new FileWriter(fileName))) {
            writer.println("Nombre,Codigo,Tipo,Clase");
            for (Usuario u : usuarios)
                writer.println(String.join(",", u.getNombre(), u.getCodigo(), u.getTipo(), u.getClase()));
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static void exportarVehiculosCSV(List<Vehiculo> vehiculos, String fileName) {
        try (PrintWriter writer = new PrintWriter(new FileWriter(fileName))) {
            writer.println("CodigoUsuario,TipoVehiculo,Modelo,Placa,Color");
            for (Vehiculo v : vehiculos)
                writer.println(String.join(",", v.getCodigoUsuario(), v.getTipoVehiculo(),
                        v.getModelo(), v.getPlaca(), v.getColor()));
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static List<Usuario> cargarUsuariosCSV(String fileName) {
        List<Usuario> usuarios = new ArrayList<>();
        try (BufferedReader reader = new BufferedReader(new FileReader(fileName))) {
            String line = reader.readLine(); // encabezado
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length == 4)
                    usuarios.add(new Usuario(parts[0], parts[1], parts[2], parts[3]));
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return usuarios;
    }

    public static List<Vehiculo> cargarVehiculosCSV(String fileName) {
        List<Vehiculo> vehiculos = new ArrayList<>();
        try (BufferedReader reader = new BufferedReader(new FileReader(fileName))) {
            String line = reader.readLine();
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length == 5)
                    vehiculos.add(new Vehiculo(parts[0], parts[1], parts[2], parts[3], parts[4]));
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return vehiculos;
    }

    //XML
    public static void exportarUsuariosXML(List<Usuario> usuarios, String fileName) {
        try {
            DocumentBuilder docBuilder = DocumentBuilderFactory.newInstance().newDocumentBuilder();
            Document doc = docBuilder.newDocument();
            Element root = doc.createElement("Usuarios");
            doc.appendChild(root);

            for (Usuario u : usuarios) {
                Element usuario = doc.createElement("Usuario");
                usuario.appendChild(crearElemento(doc, "Nombre", u.getNombre()));
                usuario.appendChild(crearElemento(doc, "Codigo", u.getCodigo()));
                usuario.appendChild(crearElemento(doc, "Tipo", u.getTipo()));
                usuario.appendChild(crearElemento(doc, "Clase", u.getClase()));
                root.appendChild(usuario);
            }
            guardarXML(doc, fileName);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void exportarVehiculosXML(List<Vehiculo> vehiculos, String fileName) {
        try {
            DocumentBuilder docBuilder = DocumentBuilderFactory.newInstance().newDocumentBuilder();
            Document doc = docBuilder.newDocument();
            Element root = doc.createElement("Vehiculos");
            doc.appendChild(root);

            for (Vehiculo v : vehiculos) {
                Element vehiculo = doc.createElement("Vehiculo");
                vehiculo.appendChild(crearElemento(doc, "CodigoUsuario", v.getCodigoUsuario()));
                vehiculo.appendChild(crearElemento(doc, "TipoVehiculo", v.getTipoVehiculo()));
                vehiculo.appendChild(crearElemento(doc, "Modelo", v.getModelo()));
                vehiculo.appendChild(crearElemento(doc, "Placa", v.getPlaca()));
                vehiculo.appendChild(crearElemento(doc, "Color", v.getColor()));
                root.appendChild(vehiculo);
            }
            guardarXML(doc, fileName);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static List<Usuario> cargarUsuariosXML(String fileName) {
        List<Usuario> usuarios = new ArrayList<>();
        try {
            Document doc = DocumentBuilderFactory.newInstance().newDocumentBuilder().parse(new File(fileName));
            NodeList lista = doc.getElementsByTagName("Usuario");
            for (int i = 0; i < lista.getLength(); i++) {
                Element e = (Element) lista.item(i);
                usuarios.add(new Usuario(
                        e.getElementsByTagName("Nombre").item(0).getTextContent(),
                        e.getElementsByTagName("Codigo").item(0).getTextContent(),
                        e.getElementsByTagName("Tipo").item(0).getTextContent(),
                        e.getElementsByTagName("Clase").item(0).getTextContent()
                ));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return usuarios;
    }

    public static List<Vehiculo> cargarVehiculosXML(String fileName) {
        List<Vehiculo> vehiculos = new ArrayList<>();
        try {
            Document doc = DocumentBuilderFactory.newInstance().newDocumentBuilder().parse(new File(fileName));
            NodeList lista = doc.getElementsByTagName("Vehiculo");
            for (int i = 0; i < lista.getLength(); i++) {
                Element e = (Element) lista.item(i);
                vehiculos.add(new Vehiculo(
                        e.getElementsByTagName("CodigoUsuario").item(0).getTextContent(),
                        e.getElementsByTagName("TipoVehiculo").item(0).getTextContent(),
                        e.getElementsByTagName("Modelo").item(0).getTextContent(),
                        e.getElementsByTagName("Placa").item(0).getTextContent(),
                        e.getElementsByTagName("Color").item(0).getTextContent()
                ));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return vehiculos;
    }

    private static Element crearElemento(Document doc, String tag, String value) {
        Element e = doc.createElement(tag);
        e.appendChild(doc.createTextNode(value));
        return e;
    }

    private static void guardarXML(Document doc, String fileName)
            throws TransformerException {
        Transformer transformer = TransformerFactory.newInstance().newTransformer();
        transformer.setOutputProperty(OutputKeys.INDENT, "yes");
        transformer.transform(new DOMSource(doc), new StreamResult(new File(fileName)));
    }
}
