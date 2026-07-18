# 🏔️ Sistema de Gestión Modular - Llanquihue Tour

## 📝 Descripción del Proyecto
Este proyecto es un prototipo de software modular desarrollado en **Java**, diseñado para iniciar la digitalización progresiva de las operaciones de la agencia de turismo **Llanquihue Tour** (Región de Los Lagos). La solución aborda problemáticas de desorganización de datos y flujos manuales mediante la aplicación rigurosa de los principios de la Programación Orientada a Objetos (POO).

---

## 🚀 Principios de POO Aplicados
El sistema demuestra el cumplimiento de las siguientes directrices técnicas:

*   **Encapsulamiento:** Uso de atributos privados (`private`) con accesos controlados mediante métodos públicos `get` y `set`.
*   **Composición:** La entidad `Persona` delega la gestión de localización a un objeto independiente de la clase `Direccion`.
*   **Herencia:** Estructura jerárquica clara extendiendo la clase abstracta `Persona` hacia clases especializadas como `Cliente`.
*   **Polimorfismo e Interfaces:** Implementación del contrato `Registrable` para garantizar un comportamiento homogéneo y procesamiento a través de listas polimórficas.
*   **Gestión de Colecciones y Archivos:** Persistencia de datos simulada mediante la lectura automatizada de archivos planos `.txt` hacia colecciones dinámicas de tipo `List`.
*   **Manejo de Excepciones:** Validación de reglas de negocio en atributos críticos (como el RUT) mediante el lanzamiento de la excepción personalizada `RutInvalidoException`.

---

## 📦 Estructura de Paquetes
El diseño arquitectónico del software se encuentra modularizado bajo el estándar de la industria:

*   `cl.duoc.llanquihuetour.app`: Contiene la clase `Main` y el flujo del menú por consola.
*   `cl.duoc.llanquihuetour.data`: Lógica de lectura de archivos e incorporación de flujos de datos.
*   `cl.duoc.llanquihuetour.exceptions`: Control y definición de excepciones personalizadas del dominio.
*   `cl.duoc.llanquihuetour.interfaces`: Contratos de comportamiento y abstracción del sistema.
*   `cl.duoc.llanquihuetour.model`: Clases de entidad, lógica de herencia y composición.

---

## 🛠️ Instrucciones de Ejecución
Para clonar y desplegar localmente este prototipo, siga estos pasos:

1.  **Clonar el repositorio:**
    ```bash
    git clone [https://github.com/TU_USUARIO/LlanquihueTourEFT.git](https://github.com/TU_USUARIO/LlanquihueTourEFT.git)
    ```
2.  **Abrir en el IDE:** Importar el proyecto en IntelliJ IDEA como un proyecto Maven existente.
3.  **Verificar dependencias:** Asegurar la carga correcta del entorno con el archivo `pom.xml`.
4.  **Ejecutar:** Iniciar la aplicación desde la clase `Main` ubicada en el paquete `app`.