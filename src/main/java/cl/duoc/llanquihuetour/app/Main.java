package cl.duoc.llanquihuetour.app;

import cl.duoc.llanquihuetour.data.ArchivoTexto;
import cl.duoc.llanquihuetour.interfaces.Registrable;
import cl.duoc.llanquihuetour.model.Cliente;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        List<Registrable> baseDatosGlobal = ArchivoTexto.cargarClientes("clientes.txt");

        Scanner sc = new Scanner(System.in);
        int opcion = 0;

        do {
            System.out.println("\n================================================");
            System.out.println("     SISTEMA DE GESTIÓN - LLANQUIHUE TOUR       ");
            System.out.println("================================================");
            System.out.println("1. Mostrar todas las entidades registradas");
            System.out.println("2. Filtrar y procesar solo Clientes");
            System.out.println("3. Salir");
            System.out.print("Seleccione una opción: ");

            if (sc.hasNextInt()) {
                opcion = sc.nextInt();
                sc.nextLine();
            } else {
                System.out.println("[ERROR] Por favor, ingrese un número válido.");
                sc.nextLine();
                continue;
            }

            switch (opcion) {
                case 1:
                    System.out.println("\n--- LISTADO GENERAL DE ENTIDADES (List<Registrable>) ---");
                    if (baseDatosGlobal.isEmpty()) {
                        System.out.println("No hay registros cargados.");
                    } else {
                        for (Registrable r : baseDatosGlobal) {
                            System.out.println(r.mostrarDatos());
                        }
                    }
                    break;

                case 2:
                    System.out.println("\n--- FILTRANDO EXCLUSIVAMENTE CLIENTES CON INSTANCEOF ---");
                    int contadorClientes = 0;

                    for (Registrable r : baseDatosGlobal) {
                        // Uso explícito de instanceof exigido en la pauta (Paso 4)
                        if (r instanceof Cliente) {
                            contadorClientes++;
                            Cliente c = (Cliente) r;

                            c.registrar();
                            System.out.println(" -> " + c.mostrarDatos());
                        }
                    }
                    System.out.println("\n[INFO] Total de clientes procesados en la colección: " + contadorClientes);
                    break;

                case 3:
                    System.out.println("\nCerrando el software de Llanquihue Tour. ¡Éxito en tu EFT!");
                    break;

                default:
                    System.out.println("[ALERTA] Opción fuera de rango. Intente nuevamente.");
            }
        } while (opcion != 3);

        sc.close();
    }
}