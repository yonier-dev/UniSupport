error id: file:///C:/Users/pipec/Desktop/Java/UniSupport/src/estructuras/ColaSolicitudes.java:
file:///C:/Users/pipec/Desktop/Java/UniSupport/src/estructuras/ColaSolicitudes.java
empty definition using pc, found symbol in pc: 
empty definition using semanticdb
empty definition using fallback
non-local guesses:

offset: 1479
uri: file:///C:/Users/pipec/Desktop/Java/UniSupport/src/estructuras/ColaSolicitudes.java
text:
```scala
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
    private Nodo siguiente;
    private int cantidad;

    // Constructor de la cola
    public ColaSolicitudes() {

        this.frente = null;
        this.fin = null;
        this.siguiente=null;
        this.cantidad = 0;
    }

    // Agrega una solicitud al final de la cola
    public void encolar(Solicitud solicitud) {
        if(frente ==null){

           this.frente =new Nodo(solicitud);
           this.fin = this.frente;
           this.cantidad++;//Incrementa una Posicion
        }else{
            this.fin.siguiente = new Nodo(solicitud);//Agrego nodo al final de la cola
            this.fin= this.fin.siguiente;//se actualiza el ultimo nodo al nuevo nodo que seria el ultimo
            this.cantidad++;//Incrementa una posicion en la cola
        }
    }

    // Retira y retorna la primera solicitud
    public Solicitud desencolar() {
        if(this.frente==null){
            this.fin=null;
            return null;
        }else{
            Nodo aux@@ = this.frente;
            this.frente=this.frente.siguiente;
            cantidad--;//se borra un nodo de la pila
        }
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
```


#### Short summary: 

empty definition using pc, found symbol in pc: 