package interfaz;

import java.util.Scanner;
import servicio.GestorSolicitudes;
import modelo.TipoSolicitante;
import modelo.EstadoSolicitud;
import modelo.Solicitud;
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
       //Me comunico con el objeto gestor de solicitudes
       GestorSolicitudes objGestor = new GestorSolicitudes();
        
        while (true) {

            // limpiar pantalla para que no se muestren los datos anteriores
            limpiarPantalla();

            // mostrar encabezado y opciones
            mostrarEncabezado(objGestor);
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

                    System.out.println("Ingresa el nombre de usuario");
                    String name = scanner.nextLine();
                    System.out.println("Que tipo de solicitante eres?");
                    System.out.println("Selecciona 1 si eres ESTUDIANTE");
                    System.out.println("Selecciona 2 si eres PROFESOR");
                    System.out.println("Selecciona 3 si eres FUNCIONARIO");
                    int typeSoli = scanner.nextInt();
                    scanner.nextLine();
                    System.out.println("Que tipo de Requerimiento solicitas?");
                    System.out.println("Selecciona 1 si es EQUIPOS");
                    System.out.println("Selecciona 2 si es CONECTIVIDAD");
                    System.out.println("Selecciona 3 si es PLATAFORMAS");
                    System.out.println("Selecciona 4 si es SOFTWARE");
                    System.out.println("Selecciona 5 si es OTRO");
                    int typeRequeri = scanner.nextInt();
                    scanner.nextLine();
                    System.out.println("Escribe una breve descripcion del problema que requieres solucionar");
                    String description=scanner.nextLine();

                    //Ejemplo
                     Solicitud nueva = objGestor.registrarSolicitud(
                            name,
                            selectTipoSolicitante(typeSoli),
                            selectTipoRequermiento(typeRequeri),
                            description);

                    if (nueva != null) {
                        System.out.println("Solicitud registrada correctamente.");
                        nueva.mostrarSolicitud();
                    } else {
                         System.out.println("No fue posible registrar la solicitud.");
                    }

                    break;

                case 2:
                    System.out.println("Buscar solicitud");
                    System.out.println("Ingresa el ID de la solicitud que deseas buscar");
                    int id = scanner.nextInt();
                    scanner.nextLine();
                    Solicitud seekSolicitud= objGestor.buscarSolicitud(id);
                    if(seekSolicitud==null){
                        System.out.println("No se encontro solicitud por lo tanto debes registrarla");
                    }else{
                        System.out.println(
                        "| ID: " + seekSolicitud.getId() +
                        " | Solicitante: " + seekSolicitud.getSolicitante() +
                        " | Tipo: " + seekSolicitud.getTipoSolicitante() +
                        " | Requerimiento: " + seekSolicitud.getTipoRequerimiento() +
                        " | Descripcion: " + seekSolicitud.getDescripcion() +
                        " | Fecha: " + seekSolicitud.getFechaRegistro() +
                        " | Estado: " + seekSolicitud.getEstado() + " |"
                        );
                    }
                    
                    break;

                case 3:
                    System.out.println("Atender siguiente solicitud");

                    Solicitud atendida = objGestor.atenderSiguiente();

                    if (atendida == null) {
                        System.out.println("No hay solicitudes pendientes.");
                    } else {
                        System.out.println("Solicitud asignada para atencion:");
                        atendida.mostrarSolicitud();
                    }

                    break;

                case 4:
                    System.out.println("Cambiar estado");

                    System.out.println("Ingresa el ID de la solicitud que deseas resolver");
                    int idResolver = scanner.nextInt();
                     scanner.nextLine();

                     boolean cambio = objGestor.cambiarEstado(
                        idResolver,
                        EstadoSolicitud.RESUELTA
                    );

                    if (cambio) {
                         System.out.println("La solicitud fue marcada como RESUELTA.");
                    } else {
                        System.out.println("No fue posible cambiar el estado.");
                        System.out.println("Verifica que exista y se encuentre EN_ATENCION.");
                     }               


                    break;

                case 5:
                    System.out.println("Cancelar solicitud");
                    System.out.println("Ingresa el ID de la solicitud que deseas cancelar");
       
                    int idCancelar = scanner.nextInt();
                    scanner.nextLine();

                    boolean cancelada = objGestor.cancelarSolicitud(idCancelar);

                    if (cancelada) {
                        System.out.println("Solicitud cancelada correctamente.");
                    } else {
                        System.out.println("No fue posible cancelar la solicitud.");
                        System.out.println("Verifica que exista y este PENDIENTE.");
                    }


                    break;

                case 6:
                    System.out.println("Consultar por estado");

                    System.out.println("Selecciona el estado que deseas consultar:");
                    System.out.println("1. PENDIENTE");
                    System.out.println("2. EN_ATENCION");
                    System.out.println("3. RESUELTA");
                    System.out.println("4. CANCELADA");

                    int opcionEstado = scanner.nextInt();
                    scanner.nextLine();
                   
                    stateSelected(opcionEstado,objGestor);


                    break;

                case 7:
                    System.out.println("Listar solicitudes por orden de ID");
                    Solicitud[] solicitudesList = objGestor.listarSolicitudes();
                    if(solicitudesList.length==0){
                        System.out.println("No hay solicitudes registradas en el sistema.");
                    }else{
                        for(Solicitud solicitud: solicitudesList){
                            solicitud.mostrarSolicitud();
                        }
                    }
                    break;

                case 8:
                    System.out.println("Estadisticas generales");

                    System.out.println("Total de solicitudes: "
                         + objGestor.obtenerTotalSolicitudes());

                    System.out.println("Solicitudes pendientes: "
                        + objGestor.contarPorEstado(EstadoSolicitud.PENDIENTE));

                    System.out.println("Solicitudes en atencion: "
                        + objGestor.contarPorEstado(EstadoSolicitud.EN_ATENCION));

                    System.out.println("Solicitudes resueltas: "
                        + objGestor.contarPorEstado(EstadoSolicitud.RESUELTA));

                    System.out.println("Solicitudes canceladas: "
                     + objGestor.contarPorEstado(EstadoSolicitud.CANCELADA));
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

    public static void mostrarEncabezado(GestorSolicitudes objGestor) {

        System.out.println(GRIS + "==================================================" + RESET);

        System.out.println(CYAN + "UniSupport" + RESET);
        System.out.println("Sistema de soporte tecnico universitario");

        System.out.println(GRIS + "--------------------------------------------------" + RESET);

        System.out.println("Registradas: "+objGestor.obtenerTotalSolicitudes());
        System.out.println(AMARILLO + "Pendientes:  "+objGestor.contarPorEstado(EstadoSolicitud.PENDIENTE) + RESET);
        System.out.println(AZUL + "En atencion: "+objGestor.contarPorEstado(EstadoSolicitud.EN_ATENCION) + RESET);
        System.out.println(VERDE + "Resueltas:   "+objGestor.contarPorEstado(EstadoSolicitud.RESUELTA) + RESET);
        System.out.println(ROJO + "Canceladas:  "+objGestor.contarPorEstado(EstadoSolicitud.CANCELADA) + RESET);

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

    public static TipoSolicitante selectTipoSolicitante(int option){
        TipoSolicitante objSolicitanteType;//Almacena el tipo Solicitante que al final va devolver
        switch (option) {
            case 1:
                   objSolicitanteType=TipoSolicitante.ESTUDIANTE;
                break;

            case 2:
                  objSolicitanteType=TipoSolicitante.PROFESOR;
                break;

            case 3:
                objSolicitanteType=TipoSolicitante.FUNCIONARIO;
                break;
        
            default:
                System.out.println("Debes seleccionar una opcion existente");
                return null;
        }
        return objSolicitanteType;
    }

     public static TipoRequerimiento selectTipoRequermiento(int option){
        TipoRequerimiento objRequerimientoType;//Almacena el tipo Solicitante que al final va devolver
        switch (option) {
            case 1:
                   objRequerimientoType=TipoRequerimiento.EQUIPOS;
                break;

            case 2:
                  objRequerimientoType=TipoRequerimiento.CONECTIVIDAD;
                break;

            case 3:
                objRequerimientoType=TipoRequerimiento.PLATAFORMAS;
                break;

             case 4:
                objRequerimientoType=TipoRequerimiento.SOFTWARE;
                break;

             case 5:
                objRequerimientoType=TipoRequerimiento.OTRO;
                break;
        
            default:
                System.out.println("Debes seleccionar una opcion existente");
                return null;
        }
        return objRequerimientoType;
    }

    public static void stateSelected(int opcionEstado,GestorSolicitudes objGestor){
           EstadoSolicitud estadoSeleccionado = null;

        switch (opcionEstado) {
            case 1:
                estadoSeleccionado = EstadoSolicitud.PENDIENTE;
                break;

            case 2:
                estadoSeleccionado = EstadoSolicitud.EN_ATENCION;
                break;

            case 3:
                estadoSeleccionado = EstadoSolicitud.RESUELTA;
                break;

            case 4:
                estadoSeleccionado = EstadoSolicitud.CANCELADA;
                break;

            default:
                System.out.println("Estado no valido.");
                break;
        }

        if (estadoSeleccionado != null) {

            Solicitud[] solicitudesEstado =
                objGestor.consultarPorEstado(estadoSeleccionado);

            if (solicitudesEstado.length == 0) {
                System.out.println("No hay solicitudes con ese estado.");
            } else {
                System.out.println("Solicitudes encontradas:");

                for (Solicitud solicitud : solicitudesEstado) {
                    solicitud.mostrarSolicitud();
                }
            }
        }

    }

}