package cl.duoc.llanquihuetour.model;

/**
 * Clase que representa la dirección física de una entidad.
 * Se utiliza para aplicar el principio de Composición en el sistema.
 */
public class Direccion {
    // Atributos privados (Principio de Encapsulamiento)
    private String calle;
    private String comuna;

    // Constructor para inicializar los atributos
    public Direccion(String calle, String comuna) {
        this.calle = calle;
        this.comuna = comuna;
    }

    // Métodos Getter y Setter (Encapsulamiento)
    public String getCalle() {
        return calle;
    }

    public void setCalle(String calle) {
        this.calle = calle;
    }

    public String getComuna() {
        return comuna;
    }

    public void setComuna(String comuna) {
        this.comuna = comuna;
    }

    // Método toString() modificado para representar el objeto como texto
    @Override
    public String toString() {
        return calle + ", " + comuna;
    }
}