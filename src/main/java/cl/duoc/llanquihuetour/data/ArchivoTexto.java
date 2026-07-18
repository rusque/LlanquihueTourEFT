package cl.duoc.llanquihuetour.data;

import cl.duoc.llanquihuetour.interfaces.Registrable;
import cl.duoc.llanquihuetour.model.Cliente;
import cl.duoc.llanquihuetour.model.Direccion;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;


public class ArchivoTexto {


    public static List<Registrable> cargarClientes(String rutaArchivo) {
        List<Registrable> listaEntidades = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(new FileReader(rutaArchivo))) {
            String linea;


            while ((linea = br.readLine()) != null) {
                String[] datos = linea.split(",");
                if (datos.length == 5) {
                    String rut = datos[0].trim();
                    String nombre = datos[1].trim();
                    String calle = datos[2].trim();
                    String comuna = datos[3].trim();
                    String tipoCliente = datos[4].trim();

                    Direccion direccion = new Direccion(calle, comuna);

                    Cliente cliente = new Cliente(rut, nombre, direccion, tipoCliente);

                    listaEntidades.add(cliente);
                }
            }
            System.out.println("[SISTEMA] Datos cargados exitosamente desde " + rutaArchivo);

        } catch (IOException e) {
            System.out.println("[ERROR] No se pudo leer el archivo de datos: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("[ERROR] Ocurrió un problema al procesar los datos: " + e.getMessage());
        }

        return listaEntidades;
    }
}