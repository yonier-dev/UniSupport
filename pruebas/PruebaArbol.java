import estructuras.ArbolSolicitudes;
import modelo.Solicitud;
import modelo.TipoRequerimiento;
import modelo.TipoSolicitante;

// Pruebas del arbol binario de busqueda (ABB) indexado por ID.
// Ejecutar desde la raiz del proyecto:
//   java -cp out PruebaArbol
public class PruebaArbol {

    private static int pruebas = 0;
    private static int fallas = 0;

    // muestra el resultado de un caso y lleva la cuenta de las fallas
    private static void verificar(String caso, boolean ok) {
        pruebas++;
        System.out.println((ok ? "[OK]    " : "[FALLA] ") + caso);
        if (!ok) {
            fallas++;
        }
    }

    // crea una solicitud de prueba con el ID indicado
    private static Solicitud solicitud(int id) {
        return new Solicitud(id, "Prueba", TipoSolicitante.ESTUDIANTE,
            TipoRequerimiento.OTRO, "Solicitud de prueba " + id);
    }

    // verifica que el arreglo no tenga null y que los ID esten en orden creciente
    private static boolean ordenado(Solicitud[] lista) {
        for (int i = 0; i < lista.length; i++) {
            if (lista[i] == null) {
                return false;
            }
            if (i > 0 && lista[i - 1].getId() >= lista[i].getId()) {
                return false;
            }
        }
        return true;
    }

    // convierte el listado en texto para mostrarlo en la evidencia
    private static String texto(Solicitud[] lista) {
        String s = "";
        for (Solicitud x : lista) {
            s += (x == null ? "null" : String.valueOf(x.getId())) + " ";
        }
        return s.trim();
    }

    public static void main(String[] args) {

        System.out.println("=== PRUEBAS DEL ARBOL BINARIO DE BUSQUEDA ===");

        // ---------------- Casos limite: arbol vacio y un elemento ----------------
        ArbolSolicitudes vacio = new ArbolSolicitudes();
        verificar("[Limite] Arbol nuevo esta vacio", vacio.estaVacio() && vacio.cantidad() == 0);
        verificar("[Limite] Buscar en arbol vacio devuelve null", vacio.buscar(100) == null);
        verificar("[Limite] Listar arbol vacio devuelve arreglo de tamano 0",
            vacio.listarInorden().length == 0);

        ArbolSolicitudes uno = new ArbolSolicitudes();
        verificar("[Limite] Insertar en arbol vacio (queda como raiz)",
            uno.insertar(solicitud(50)) && uno.cantidad() == 1 && uno.buscar(50) != null);

        // ---------------- Casos normales ----------------
        ArbolSolicitudes arbol = new ArbolSolicitudes();
        int[] ids = {50, 30, 70, 20, 40, 60, 80};
        boolean todas = true;
        for (int id : ids) {
            todas = todas && arbol.insertar(solicitud(id));
        }
        verificar("[Normal] Insertar 7 IDs (50, 30, 70, 20, 40, 60, 80): todas aceptadas",
            todas && arbol.cantidad() == 7);

        boolean encontradas = true;
        for (int id : ids) {
            Solicitud s = arbol.buscar(id);
            encontradas = encontradas && s != null && s.getId() == id;
        }
        verificar("[Normal] Buscar cada uno de los 7 IDs los encuentra", encontradas);

        Solicitud[] lista = arbol.listarInorden();
        verificar("[Normal] Recorrido inorden: " + texto(lista),
            lista.length == 7 && ordenado(lista) && lista[0].getId() == 20 && lista[6].getId() == 80);

        // ---------------- Casos de error ----------------
        verificar("[Error] Insertar ID duplicado (40) se rechaza y la cantidad sigue en 7",
            !arbol.insertar(solicitud(40)) && arbol.cantidad() == 7);
        verificar("[Error] Insertar ID duplicado de la raiz (50) se rechaza",
            !arbol.insertar(solicitud(50)) && arbol.cantidad() == 7);
        verificar("[Error] Buscar ID inexistente (45) devuelve null", arbol.buscar(45) == null);
        verificar("[Error] Buscar ID menor que todos (1) devuelve null", arbol.buscar(1) == null);
        verificar("[Error] Buscar ID mayor que todos (999999) devuelve null", arbol.buscar(999999) == null);

        // ---------------- Peor caso: IDs en orden (el ABB degenera) ----------------
        ArbolSolicitudes ascendente = new ArbolSolicitudes();
        boolean ok = true;
        for (int id = 1; id <= 1000; id++) {
            ok = ok && ascendente.insertar(solicitud(id));
        }
        verificar("[Limite] 1000 IDs ascendentes (peor caso, altura n): insertados y ordenados",
            ok && ascendente.cantidad() == 1000 && ordenado(ascendente.listarInorden())
            && ascendente.buscar(1000) != null);

        ArbolSolicitudes descendente = new ArbolSolicitudes();
        ok = true;
        for (int id = 1000; id >= 1; id--) {
            ok = ok && descendente.insertar(solicitud(id));
        }
        verificar("[Limite] 1000 IDs descendentes: insertados y listados en orden creciente",
            ok && descendente.cantidad() == 1000 && ordenado(descendente.listarInorden()));

        System.out.println("Resultado: " + (pruebas - fallas) + " de " + pruebas + " pruebas correctas.");
        System.exit(fallas == 0 ? 0 : 1);
    }
}
