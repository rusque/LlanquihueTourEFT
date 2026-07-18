package cl.duoc.llanquihuetour.interfaces;

/**
 * Interfaz que define las operaciones comunes para cualquier entidad
 * que requiera ser gestionada o mostrada en el sistema de Llanquihue Tour.
 */
public interface Registrable {
    void registrar();
    String mostrarDatos();
}