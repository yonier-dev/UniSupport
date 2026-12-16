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

        // TODO: Implementar
        return null;
    }

    // busca una solicitud mediante su identificador
    public Solicitud buscarSolicitud(int id) {

        // busca y retorna la solicitud almacenada en el arbol
        return this.arbol.buscar(id);
    }

    // Atiende la siguiente solicitud pendiente
    public Solicitud atenderSiguiente() {
        // TODO: Implementar
        return null;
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
        // TODO: Implementar
        return false;
    }

    // Consulta las solicitudes por estado
    public Solicitud[] consultarPorEstado(EstadoSolicitud estado) {
        // TODO: Implementar
        return null;
    }

    // Lista todas las solicitudes ordenadas por ID
    public Solicitud[] listarSolicitudes() {
        // TODO: Implementar
        return null;
    }

    // retorna la cantidad total de solicitudes registradas
    public int obtenerTotalSolicitudes() {

        // consulta la cantidad de solicitudes almacenadas en el arbol
        return this.arbol.cantidad();
    }

    // Obtiene la cantidad de solicitudes por estado
    public int contarPorEstado(EstadoSolicitud estado) {
        // TODO: Implementar
        return 0;
    }
}