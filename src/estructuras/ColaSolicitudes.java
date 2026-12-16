package estructuras;

import modelo.Solicitud;

public class ColaSolicitudes {

    private class Nodo {

        // Atributos del nodo
        private Solicitud solicitud;
        private Nodo siguiente;

        // Constructor del nodo
        public Nodo(Solicitud solicitud) {
            this.solicitud = solicitud;
            this.siguiente = null;
        }
    }

    // Atributos de la cola
    private Nodo frente;
    private Nodo fin;
    private int cantidad;

    // Constructor de la cola
    public ColaSolicitudes() {
        this.frente = null;
        this.fin = null;
        this.cantidad = 0;
    }

    // Agrega una solicitud al final de la cola
    public void encolar(Solicitud solicitud) {
        // TODO: Implementar
    }

    // Retira y retorna la primera solicitud
    public Solicitud desencolar() {
        // TODO: Implementar
        return null;
    }

    // Consulta la primera solicitud sin retirarla
    public Solicitud frente() {
        // TODO: Implementar
        return null;
    }

    // Elimina una solicitud de la cola mediante su ID
    public boolean eliminar(int id) {
        // TODO: Implementar
        return false;
    }

    // Retorna la cantidad de solicitudes pendientes
    public int cantidad() {
        // TODO: Implementar
        return 0;
    }

    // Comprueba si la cola esta vacia
    public boolean estaVacia() {
        // TODO: Implementar
        return false;
    }
}