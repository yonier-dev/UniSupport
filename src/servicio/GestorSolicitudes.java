package servicio;

import modelo.Solicitud;
import modelo.EstadoSolicitud;
import modelo.TipoSolicitante;
import modelo.TipoRequerimiento;

import estructuras.ArbolSolicitudes;
import estructuras.ColaSolicitudes;

import java.util.Random;

public class GestorSolicitudes {

    // Atributos del gestor
    private ArbolSolicitudes arbol;
    private ColaSolicitudes cola;
    private Random random;

    // Constructor del gestor
    public GestorSolicitudes() {
        this.arbol = new ArbolSolicitudes();
        this.cola = new ColaSolicitudes();
        this.random = new Random();
    }

    // genera un identificador unico de seis digitos
    private int generarId() {

        // variable que almacena el identificador generado
        int id;

        // genera un identificador al menos una vez
        do {

            // genera un numero aleatorio entre 100000 y 999999
            id = 100000 + this.random.nextInt(900000);

        // repite el proceso mientras el identificador exista en el arbol
        } while (this.arbol.buscar(id) != null);

        // retorna el identificador disponible
        return id;
    }

    // Registra una nueva solicitud
    public Solicitud registrarSolicitud(
            String solicitante,
            TipoSolicitante tipoSolicitante,
            TipoRequerimiento tipoRequerimiento,
            String descripcion) {

        // Validacion de los datos recibidos
        if (solicitante == null || solicitante.isBlank() ||
            tipoSolicitante == null ||
            tipoRequerimiento == null ||
            descripcion == null || descripcion.isBlank()) {
            return null;
        }

        // se Genera un ID random que no exista en el árbol
        int id = this.generarId();

        // Crear el objeto solicitud
        Solicitud nueva = new Solicitud(
            id,
            solicitante,
            tipoSolicitante,
            tipoRequerimiento,
            descripcion
        );

        // Intentar insertar la solicitud en el árbol
        boolean insertada = this.arbol.insertar(nueva);

        if (!insertada) {
            return null;
        }

        // Agregar la misma solicitud a la cola de pendientes
        this.cola.encolar(nueva);

        // Retornar la solicitud registrada
        return nueva;
    }

    // busca una solicitud mediante su identificador
    public Solicitud buscarSolicitud(int id) {

        // busca y retorna la solicitud almacenada en el arbol
        return this.arbol.buscar(id);
    }

    // Atiende la siguiente solicitud pendiente
    public Solicitud atenderSiguiente() {
       // Retirar la primera solicitud de la cola
        Solicitud solicitud = this.cola.desencolar();

        // Si la cola está vacía, no hay solicitudes para atender
        if (solicitud == null) {
            return null;
        }

        // Cambiar su estado a en atencion
        solicitud.setEstado(EstadoSolicitud.EN_ATENCION);

        // devuelve la solicitud que comenzó a atenderse
        return solicitud;
        
    }

    /// cambia el estado de una solicitud
    public boolean cambiarEstado(int id, EstadoSolicitud estado) {

        // busca la solicitud mediante su identificador
        Solicitud solicitud = this.buscarSolicitud(id);

        // verifica si la solicitud existe y si el estado es valido
        if (solicitud == null || estado == null) {
            return false;
        }

        // obtiene el estado actual de la solicitud
        EstadoSolicitud estadoActual = solicitud.getEstado();

        // verifica si la solicitud ya se encuentra cerrada
        if (estadoActual == EstadoSolicitud.RESUELTA ||
            estadoActual == EstadoSolicitud.CANCELADA) {

            // impide modificar una solicitud cerrada
            return false;
        }

        // verifica si se quiere cancelar la solicitud
        if (estado == EstadoSolicitud.CANCELADA) {

            // delega la cancelacion al metodo correspondiente
            return this.cancelarSolicitud(id);
        }

        // verifica si una solicitud en atencion puede ser resuelta
        if (estadoActual == EstadoSolicitud.EN_ATENCION &&
            estado == EstadoSolicitud.RESUELTA) {

            // actualiza el estado de la solicitud
            solicitud.setEstado(estado);

            // indica que el cambio fue exitoso
            return true;
        }

        // rechaza cualquier otra transicion de estado
        return false;
    }

    // Cancela una solicitud
    public boolean cancelarSolicitud(int id) {
        // Buscar la solicitud en el árbol
        Solicitud solicitud = this.buscarSolicitud(id);

        // Verificar que en efecto exista la solicitud
        if (solicitud == null) {
         return false;
        }

        // Obtener el estado actual
        EstadoSolicitud estadoActual = solicitud.getEstado();

        // Solo es permitido cancelar solicitudes pendientes o en atención
        if (estadoActual != EstadoSolicitud.PENDIENTE &&
            estadoActual != EstadoSolicitud.EN_ATENCION) {
            return false;
        }

        // Si la solicitud esta en pendiente. Esta debe eliminarse de la cola
        if (estadoActual == EstadoSolicitud.PENDIENTE) {

             boolean eliminada = this.cola.eliminar(id);

            // Si no se pudo eliminar de la cola, no cancelar
             if (!eliminada) {
                return false;
            }
        }

        // se actualiza el estado de la solicitud
        solicitud.setEstado(EstadoSolicitud.CANCELADA);
        return true;
    
    }

    // Consulta las solicitudes por estado
    public Solicitud[] consultarPorEstado(EstadoSolicitud estado) {
         if (estado == null) {
            return new Solicitud[0];
        }

        // obtiene todas las solicitudes del árbol
        Solicitud[] todas = this.arbol.listarInorden();

        // cuenta la cantidad de cuántas coinciden con el estado solicitado
        int cantidad = this.contarPorEstado(estado);

        // se crea un nuevo array con el tamaño exacto
        Solicitud[] resultado = new Solicitud[cantidad];

        // Incrementa únicamente en las solicitudes que coinciden
        int indice = 0;
       
        for (Solicitud solicitud : todas) {
            if (solicitud.getEstado() == estado) {
                resultado[indice] = solicitud;
                indice++;
            }
        }

        return resultado;
    }

    // Lista todas las solicitudes ordenadas por ID
    public Solicitud[] listarSolicitudes() {
       
         return this.arbol.listarInorden();
    }

    // retorna la cantidad total de solicitudes registradas
    public int obtenerTotalSolicitudes() {

        // consulta la cantidad de solicitudes almacenadas en el arbol
        return this.arbol.cantidad();
    }

    // Obtiene la cantidad de solicitudes por estado
    public int contarPorEstado(EstadoSolicitud estado) {
        //Si no hay solitudes devuelve 0
        if (estado == null) {
            return 0;
        }

        // Obtiene todas las solicitudes almacenadas en el arbol
        Solicitud[] todas = this.arbol.listarInorden();

        int contador = 0;

        // Se recorren las solicitudes y se cuentan las que coinciden con el estado
        for (Solicitud solicitud : todas) {
            if (solicitud.getEstado() == estado) {
                contador++;
            }
        }

        return contador;
        
    }
}