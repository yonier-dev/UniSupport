error id: file:///C:/Users/pipec/Desktop/Java/UniSupport/src/interfaz/MenuConsola.java:interfaz/MenuConsola#`<init>`().
file:///C:/Users/pipec/Desktop/Java/UniSupport/src/interfaz/MenuConsola.java
empty definition using pc, found symbol in pc: 
found definition using semanticdb; symbol interfaz/MenuConsola#`<init>`().
empty definition using fallback
non-local guesses:

offset: 307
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

// Estructuras principales del sistema
private static Arb@@olSolicitudes arbol = new ArbolSolicitudes();
private static ColaSolicitudes cola = new ColaSolicitudes();

// Generador de identificadores
private static int siguienteId = 1;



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
}
```


#### Short summary: 

empty definition using pc, found symbol in pc: 