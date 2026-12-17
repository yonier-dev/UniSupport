import estructuras.ColaSolicitudes;
import modelo.Solicitud;
import modelo.TipoRequerimiento;
import modelo.TipoSolicitante;

// Pruebas de la cola enlazada de solicitudes pendientes (politica FIFO).
// Ejecutar desde la raiz del proyecto:
//   java -cp out PruebaCola
public class PruebaCola {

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

    public static void main(String[] args) {

        System.out.println("=== PRUEBAS DE LA COLA (FIFO) ===");

        // ---------------- Casos limite: cola vacia ----------------
        ColaSolicitudes vacia = new ColaSolicitudes();
        verificar("[Limite] Cola nueva esta vacia", vacia.estaVacia() && vacia.cantidad() == 0);
        verificar("[Limite] Desencolar en cola vacia devuelve null", vacia.desencolar() == null);
        verificar("[Limite] Consultar frente en cola vacia devuelve null", vacia.frente() == null);
        verificar("[Limite] Eliminar en cola vacia devuelve false", !vacia.eliminar(1));

        // ---------------- Casos normales ----------------
        ColaSolicitudes cola = new ColaSolicitudes();
        cola.encolar(solicitud(1));
        cola.encolar(solicitud(2));
        cola.encolar(solicitud(3));
        verificar("[Normal] Encolar 3 solicitudes: cantidad = 3", cola.cantidad() == 3 && !cola.estaVacia());
        verificar("[Normal] Frente muestra la primera (ID 1) sin retirarla",
            cola.frente().getId() == 1 && cola.cantidad() == 3);
        verificar("[Normal] Desencolar respeta el orden de llegada: 1, 2, 3",
            cola.desencolar().getId() == 1
            && cola.desencolar().getId() == 2
            && cola.desencolar().getId() == 3);
        verificar("[Normal] Despues de desencolar todo, la cola queda vacia",
            cola.estaVacia() && cola.cantidad() == 0 && cola.frente() == null);

        // ---------------- Eliminar por ID (cancelacion) ----------------
        ColaSolicitudes c2 = new ColaSolicitudes();
        for (int id = 1; id <= 5; id++) {
            c2.encolar(solicitud(id));
        }
        verificar("[Normal] Eliminar el primero (ID 1)", c2.eliminar(1) && c2.frente().getId() == 2);
        verificar("[Normal] Eliminar uno intermedio (ID 3)", c2.eliminar(3) && c2.cantidad() == 3);
        verificar("[Limite] Eliminar el ultimo (ID 5)", c2.eliminar(5) && c2.cantidad() == 2);
        c2.encolar(solicitud(6));
        verificar("[Limite] Tras eliminar el ultimo, lo nuevo queda al final (orden 2, 4, 6)",
            c2.desencolar().getId() == 2
            && c2.desencolar().getId() == 4
            && c2.desencolar().getId() == 6
            && c2.estaVacia());

        ColaSolicitudes c3 = new ColaSolicitudes();
        c3.encolar(solicitud(9));
        verificar("[Limite] Eliminar el unico elemento deja la cola vacia",
            c3.eliminar(9) && c3.estaVacia() && c3.frente() == null);
        c3.encolar(solicitud(10));
        verificar("[Limite] La cola se puede reutilizar despues de vaciarla",
            c3.frente().getId() == 10 && c3.cantidad() == 1);

        // ---------------- Casos de error ----------------
        verificar("[Error] Eliminar un ID que no esta devuelve false y no cambia la cantidad",
            !c3.eliminar(99) && c3.cantidad() == 1);

        // ---------------- Volumen ----------------
        ColaSolicitudes grande = new ColaSolicitudes();
        for (int id = 1; id <= 10000; id++) {
            grande.encolar(solicitud(id));
        }
        boolean enOrden = true;
        for (int id = 1; id <= 10000; id++) {
            if (grande.desencolar().getId() != id) {
                enOrden = false;
            }
        }
        verificar("[Limite] 10.000 solicitudes salen en el mismo orden en que entraron",
            enOrden && grande.estaVacia());

        System.out.println("Resultado: " + (pruebas - fallas) + " de " + pruebas + " pruebas correctas.");
        System.exit(fallas == 0 ? 0 : 1);
    }
}
