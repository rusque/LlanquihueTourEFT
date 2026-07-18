package cl.duoc.llanquihuetour.model;

import cl.duoc.llanquihuetour.exceptions.RutInvalidoException;
import cl.duoc.llanquihuetour.interfaces.Registrable;

/**
 * Clase abstracta que sirve como base para todas las personas del sistema
 * (Clientes, Guías, etc.), aplicando herencia, encapsulamiento y composición.
 */
public abstract class Persona implements Registrable {
    // Atributos privados (Encapsulamiento)
    private String rut;
    private String nombre;
    private Direccion direccion; // Composición: Persona "tiene una" Dirección

    // Constructor que lanza nuestra excepción personalizada si el RUT es inválido
    public Persona(String rut, String nombre, Direccion direccion) throws RutInvalidoException {
        if (!validarRut(rut)) {
            throw new RutInvalidoException("El RUT '" + rut + "' no es válido. Debe contener al menos un guion.");
        }
        this.rut = rut;
        this.nombre = nombre;
        this.direccion = direccion;
    }

    /**
     * Validador básico de RUT para cumplir con las reglas de negocio del caso.
     * Verifica que el RUT no sea nulo y contenga al menos un guion de separación.
     */
    private boolean validarRut(String rut) {
        return rut != null && rut.contains("-");
    }

    // --- GETTERS Y SETTERS (Encapsulamiento) ---
    public String getRut() {
        return rut;
    }

    public void setRut(String rut) {
        this.rut = rut;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public Direccion getDireccion() {
        return direccion;
    }

    public void setDireccion(Direccion direccion) {
        this.direccion = direccion;
    }

    // Método toString() heredable para formatear los datos comunes
    @Override
    public String toString() {
        return "RUT: " + rut + " | Nombre: " + nombre + " | Dirección: " + direccion.toString();
    }
}