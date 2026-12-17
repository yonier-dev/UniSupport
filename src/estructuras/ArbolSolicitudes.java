
package estructuras;

import modelo.Solicitud;

// clase que representa nuestro arbol binario de busqueda
public class ArbolSolicitudes {

    // referencia al hijo izquierdo del nodo
        private Nodo izquierdo;

        // referencia al hijo derecho del nodo
        private Nodo derecho;

    // clase interna que representa cada nodo del arbol
    private class Nodo {

        // almacena el objeto solicitud con toda su informacion
        private Solicitud solicitud;
        // referencia al hijo izquierdo del nodo
        private Nodo izquierdo;

        // referencia al hijo derecho del nodo
        private Nodo derecho;


        // constructor que recibe la solicitud que se desea almacenar
        public Nodo(Solicitud solicitud) {

            // guarda la solicitud recibida en el nodo
            this.solicitud = solicitud;

            // inicializa el hijo izquierdo como vacio
            this.izquierdo = null;

            // inicializa el hijo derecho como vacio
            this.derecho = null;
        }
    }

    // referencia al primer nodo del arbol
    private Nodo raiz;

    // contador que almacena la cantidad de solicitudes registradas
    private int cantidad;

    // constructor que permite crear un arbol vacio
    public ArbolSolicitudes() {

        // el arbol comienza sin ningun nodo
        this.raiz = null;

        // inicialmente no existen solicitudes registradas
        this.cantidad = 0;
    }

    // inserta una solicitud respetando el orden de los identificadores
    public boolean insertar(Solicitud solicitud) {

        // verifica si el arbol se encuentra vacio
        if (this.raiz == null) {
            //Insercion de la raiz se da porque el arbol esta vacio
            // crea un nuevo nodo y lo convierte en la raiz
            this.raiz = new Nodo(solicitud);//Creo el nodo almacenando el objeto solicitud
            // aumenta en uno la cantidad de solicitudes
            this.cantidad++;
            // indica que la solicitud fue insertada correctamente
            return true;
        }

        // crea una referencia para recorrer el arbol sin modificar la raiz
        Nodo actual = this.raiz;

        // obtiene el identificador de la solicitud que queremos insertar
        int id = solicitud.getId();

        // recorre el arbol mientras exista un nodo por visitar
        while (actual != null) {

            // compara si el nuevo id es menor que el id del nodo actual
            if (id < actual.solicitud.getId()) {

                // verifica si el hijo izquierdo esta vacio
                if(actual.izquierdo ==null ){
                    // si esta vacio se debe crear el nuevo nodo izquierdo
                    actual.izquierdo = new Nodo(solicitud);//Creo nuevo nodo ala izq con nueva solicitud
                    this.cantidad++;//Incrementa cantidad de solicitudes
                    return true;//Para indicar que la solicitud fue ingresada correctamente
                }else{
                     // si no esta vacio avanzar hacia el hijo izquierdo
                    actual = actual.izquierdo;
                }

            // compara si el nuevo id es mayor que el id del nodo actual
            } else if (id > actual.solicitud.getId()) {

                // verifica si el hijo derecho esta vacio
                if(actual.derecho ==null ){
                    // si esta vacio se debe crear el nuevo nodo derecho
                    actual.derecho = new Nodo(solicitud);//Creo nuevo nodo ala der con nueva solicitud
                    this.cantidad++;//Incrementa cantidad de solicitudes
                    return true;//Para indicar que la solicitud fue ingresada correctamente
                }else{
                     // si no esta vacio avanzar hacia el hijo derecho
                    actual = actual.derecho;
                }

            // si no es menor ni mayor significa que los ids son iguales
            } else {
                // rechaza la insercion porque el id ya existe
                return false;
            }
        }

        // indica que no se realizo ninguna insercion
        return false;
    }

    // busca una solicitud dentro del arbol mediante su identificador
    public Solicitud buscar(int id) {

        // comienza la busqueda desde la raiz del arbol
        Nodo actual = this.raiz;

        // continua la busqueda mientras exista un nodo por revisar
        while (actual != null) {

            // verifica si el id buscado coincide con el id actual
            if (id == actual.solicitud.getId()) {

                // retorna el objeto solicitud encontrado
                return actual.solicitud;
            }

            // si el id es menor avanzar hacia el hijo izquierdo
            if(id < actual.solicitud.getId()){
                actual = actual.izquierdo;//Avanza hacia el hijo izquierdo
            }else if(id > actual.solicitud.getId()){// si el id es mayor avanzar hacia el hijo derecho
                actual=actual.derecho;//Avanza hacia la derecha
            }
        }

        // retorna null cuando no se encuentra la solicitud
        return null;
    }

    // retorna todas las solicitudes ordenadas de menor a mayor id
    public Solicitud[] listarInorden() {//Array con la lista de ID's ordenados

        // crea un arreglo con espacio para todas las solicitudes
        Solicitud[] solicitudes = new Solicitud[this.cantidad];

        // inicia el recorrido desde la raiz y la posicion cero del arreglo
        recorrerInorden(this.raiz, solicitudes, 0);

        // retorna el arreglo con las solicitudes ordenadas
        return solicitudes;
    }

    // metodo auxiliar recursivo para realizar el recorrido inorden
    private int recorrerInorden(

            // nodo que se esta visitando actualmente
            Nodo nodo,

            // arreglo donde se almacenaran las solicitudes
            Solicitud[] solicitudes,

            // posicion disponible dentro del arreglo
            int indice) {

                

        // caso base que verifica si el nodo actual no existe
        if (nodo == null) {

            // retorna el indice sin modificarlo
            return indice;
        }  

        // pendiente: recorrer primero el subarbol izquierdo
        indice =  recorrerInorden(nodo.izquierdo,solicitudes,indice);
        // actualizar el indice con el resultado de la llamada recursiva

        // guardar la solicitud del nodo actual en el arreglo
        solicitudes[indice]= nodo.solicitud;
        // incrementar el indice para utilizar la siguiente posicion
        indice++;
        // recorrer el subarbol derecho
        indice = recorrerInorden(nodo.derecho,solicitudes,indice);
        // retornar la siguiente posicion disponible del arreglo
        return indice;
    }

    // retorna la cantidad total de solicitudes almacenadas
    public int cantidad() {

        // devuelve el valor del contador sin recorrer el arbol
        return this.cantidad;
    }

    // comprueba si el arbol se encuentra vacio
    public boolean estaVacio() {

        // retorna true si la raiz es null o false si existe una raiz
        return this.raiz == null;
    }
}