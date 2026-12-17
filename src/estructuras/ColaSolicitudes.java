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
        Nodo aux=null;
        if(this.frente==null){
            return null;
        }else{
            aux = this.frente;
            this.frente=this.frente.siguiente;
            this.cantidad--;//se borra un nodo de la cola
            if(frente==null) this.fin=null;
        }
        return aux.solicitud;
    }

    // Consulta la primera solicitud sin retirarla
    public Solicitud frente() {
        //Si es nullo devuelve null es decir no hay nada
        if(frente==null) return null;

        return this.frente.solicitud;//Si hay un valor devuelve el objeto con la primera solicitud
    }

    // Elimina una solicitud de la cola mediante su ID
    public boolean eliminar(int id) {

        if(this.frente==null) return false;
       Nodo aux=this.frente;//Guarda referencia del nodo frente para no modificar la cola original
       Nodo anteriorAux=null;
       //Si se encuentra un nodo de la cola equivalente con el id se termina ciclo o si aux es igual a null
        while(aux != null && aux.solicitud.getId()!=id ){
            anteriorAux=aux;
            aux=aux.siguiente;
        }
        // Si no se encontro ID no se borra nada
        if (aux == null) {
         return false;
        }

        // Caso en que se elimina el primer nodo de la cola
        if (anteriorAux == null) {
            this.frente = aux.siguiente;
        } else {
        // Caso en que se elimina un nodo intermedio o el último nodo
            anteriorAux.siguiente = aux.siguiente;
        }

    // si el nodo que se elimino era el último se actualiza el nuevo nodo fin
        if (aux == this.fin) {
         this.fin = anteriorAux;
        }
        this.cantidad--;//Se disminuye un elemento en la cola
        return true;//Devuelve verdadero si en efecto se borro el nodo correctamente
    }

    // Retorna la cantidad de solicitudes pendientes
    public int cantidad() {
       
        return this.cantidad;
    }

    // Comprueba si la cola esta vacia
    public boolean estaVacia() {
        if(this.frente!=null) return false;
        return true;
    }
}