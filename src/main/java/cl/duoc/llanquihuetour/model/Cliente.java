package cl.duoc.llanquihuetour.model;

import cl.duoc.llanquihuetour.exceptions.RutInvalidoException;

public class Cliente extends Persona {

    private String tipoCliente;

    // Constructor que invoca al constructor de la clase padre (super)
    public Cliente(String rut, String nombre, Direccion direccion, String tipoCliente) throws RutInvalidoException {
        super(rut, nombre, direccion); // Llama al constructor de Persona (Herencia)
        this.tipoCliente = tipoCliente;
    }


    public String getTipoCliente() {
        return tipoCliente;
    }

    public void setTipoCliente(String tipoCliente) {
        this.tipoCliente = tipoCliente;
    }


    @Override
    public void registrar() {
            System.out.println("Guardando cliente '" + getNombre() + "' de forma exitosa en la base de datos.");
    }

    @Override
    public String mostrarDatos() {
        // Combinamos los datos genéricos del toString() de Persona con el atributo específico de Cliente
        return "[CLIENTE] " + super.toString() + " | Tipo Categoría: " + tipoCliente;
    }
}