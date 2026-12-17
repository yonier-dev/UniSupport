error id: file:///C:/Users/pipec/Desktop/Java/UniSupport/src/interfaz/MenuConsola.java:_empty_/Solicitud#
file:///C:/Users/pipec/Desktop/Java/UniSupport/src/interfaz/MenuConsola.java
empty definition using pc, found symbol in pc: _empty_/Solicitud#
empty definition using semanticdb
empty definition using fallback
non-local guesses:

offset: 1056
uri: file:///C:/Users/pipec/Desktop/Java/UniSupport/src/interfaz/MenuConsola.java
text:
```scala
package interfaz;

import java.util.Scanner;
import estructuras.ArbolSolicitudes;
import estructuras.ColaSolicitudes;
import modelo.Solicitud;
import modelo.EstadoSolicitud;
import modelo.TipoSolicitante;
import modelo.TipoRequerimiento;


public class MenuConsola {

    //estos atributos ponen colores a la interfaz para que sea más atractivo :)
    private static final String RESET = "\033[0m";
    private static final String CYAN = "\033[96m";
    private static final String VERDE = "\033[92m";
    private static final String AMARILLO = "\033[93m";
    private static final String AZUL = "\033[94m";
    private static final String ROJO = "\033[91m";
    private static final String GRIS = "\033[90m";

    public static void menu() {

        //variable de scanner para leer la entrada del usuario
        Scanner scanner = new Scanner(System.in);
        //Comunicacion con los objetos
        ArbolSolicitudes ObjTree= new ArbolSolicitudes();
        ColaSolicitudes objTail = new ColaSolicitudes();
        Solicitu@@d objSolicitud = new Solicitud(0, AZUL, null, null, AMARILLO)
        EstadoSolicitud objSolicitudState;
        TipoSolicitante objSolicitanteState;
        TipoRequerimiento objRequerimientoState;

        while (true) {

            // limpiar pantalla para que no se muestren los datos anteriores
            limpiarPantalla();

            // mostrar encabezado y opciones
            mostrarEncabezado();
            mostrarOpciones();

            System.out.print(VERDE + "Seleccione una opcion: " + RESET);
            
            // se verifica que el usuario haya ingresado un número válido
            if (!scanner.hasNextInt()) {
                scanner.nextLine();
                System.out.println(ROJO + "Ingrese una opcion numerica." + RESET);
                pausar(scanner);
                continue;
            }

            int opcion = scanner.nextInt();
            scanner.nextLine();

            switch (opcion) {

                case 1:
                    System.out.println("Registrar solicitud");
                    break;

                case 2:
                    System.out.println("Buscar solicitud");
                    break;

                case 3:
                    System.out.println("Atender siguiente");
                    break;

                case 4:
                    System.out.println("Cambiar estado");
                    break;

                case 5:
                    System.out.println("Cancelar solicitud");
                    break;

                case 6:
                    System.out.println("Consultar por estado");
                    break;

                case 7:
                    System.out.println("Listar solicitudes");
                    break;

                case 8:
                    System.out.println("Estadisticas generales");
                    break;

                case 0:
                    System.out.println(VERDE +
                        "Gracias por utilizar UniSupport." + RESET);
                    scanner.close();
                    return;

                default:
                    System.out.println(ROJO +
                        "Opcion no valida." + RESET);
                    break;
            }

            pausar(scanner);
        }
    }

    public static void mostrarEncabezado() {

        System.out.println(GRIS + "==================================================" + RESET);

        System.out.println(CYAN + "UniSupport" + RESET);
        System.out.println("Sistema de soporte tecnico universitario");

        System.out.println(GRIS + "--------------------------------------------------" + RESET);

        System.out.println("Registradas: 0");
        System.out.println(AMARILLO + "Pendientes:  0" + RESET);
        System.out.println(AZUL + "En atencion: 0" + RESET);
        System.out.println(VERDE + "Resueltas:   0" + RESET);
        System.out.println(ROJO + "Canceladas:  0" + RESET);

        System.out.println(GRIS + "--------------------------------------------------" + RESET);
    }

    public static void mostrarOpciones() {

        System.out.println("[1] Registrar solicitud");
        System.out.println("[2] Buscar solicitud");
        System.out.println("[3] Atender siguiente");
        System.out.println("[4] Cambiar estado");
        System.out.println("[5] Cancelar solicitud");
        System.out.println("[6] Consultar por estado");
        System.out.println("[7] Listar solicitudes");
        System.out.println("[8] Estadisticas generales");

        System.out.println();
        System.out.println("[0] Salir del sistema");
        System.out.println();

        System.out.println(GRIS + "==================================================" + RESET);
    }

    public static void pausar(Scanner scanner) {

        System.out.println("\nPresione ENTER para continuar...");
        scanner.nextLine();
    }

    public static void limpiarPantalla() {
        // Limpiar la pantalla en sistemas Unix/Linux
        System.out.print("\033[H\033[2J");
        System.out.flush();
    }

    //Metodos que van dentro del switchCase
    private static void registrarSolicitud(Scanner scanner) {

    System.out.println("\n===== REGISTRAR SOLICITUD =====");

    System.out.print("Nombre del solicitante: ");
    String solicitante = scanner.nextLine();

    System.out.println("\nTipo de solicitante:");
    for (TipoSolicitante tipo : TipoSolicitante.values()) {
        System.out.println((tipo.ordinal() + 1) + ". " + tipo);
    }

    System.out.print("Seleccione una opcion: ");
    int opcionTipo = scanner.nextInt();
    scanner.nextLine();

    if (opcionTipo < 1 ||
        opcionTipo > TipoSolicitante.values().length) {

        System.out.println(ROJO + "Tipo de solicitante invalido." + RESET);
        return;
    }

    TipoSolicitante tipoSolicitante =
        TipoSolicitante.values()[opcionTipo - 1];

    System.out.println("\nTipo de requerimiento:");
    for (TipoRequerimiento tipo : TipoRequerimiento.values()) {
        System.out.println((tipo.ordinal() + 1) + ". " + tipo);
    }

    System.out.print("Seleccione una opcion: ");
    int opcionRequerimiento = scanner.nextInt();
    scanner.nextLine();

    if (opcionRequerimiento < 1 ||
        opcionRequerimiento > TipoRequerimiento.values().length) {

        System.out.println(ROJO + "Tipo de requerimiento invalido." + RESET);
        return;
    }

    TipoRequerimiento tipoRequerimiento =
        TipoRequerimiento.values()[opcionRequerimiento - 1];

    System.out.print("\nDescripcion del problema: ");
    String descripcion = scanner.nextLine();

    // Crear el objeto solicitud
    Solicitud nueva = new Solicitud(
        siguienteId,
        solicitante,
        tipoSolicitante,
        tipoRequerimiento,
        descripcion
    );

    // Guardar la solicitud en el ABB
    boolean registrada = arbol.insertar(nueva);

    if (registrada) {

        // Agregar la solicitud a la cola FIFO
        cola.encolar(nueva);

        System.out.println(VERDE +
            "\nSolicitud registrada correctamente." + RESET);

        nueva.mostrarSolicitud();

        siguienteId++;

    } else {
        System.out.println(ROJO +
            "No fue posible registrar la solicitud." + RESET);
    }
}









}
```


#### Short summary: 

empty definition using pc, found symbol in pc: _empty_/Solicitud#