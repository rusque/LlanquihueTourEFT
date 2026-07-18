package cl.duoc.llanquihuetour.exceptions;

/**
 * Excepción personalizada para controlar ingresos de RUT inválidos
 * en el sistema de Llanquihue Tour.
 */
public class RutInvalidoException extends Exception {

    // Constructor que recibe un mensaje personalizado de error
    public RutInvalidoException(String mensaje) {
        super(mensaje);
    }
}