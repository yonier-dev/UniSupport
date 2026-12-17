import modelo.EstadoSolicitud;
import modelo.Solicitud;
import modelo.TipoRequerimiento;
import modelo.TipoSolicitante;
import servicio.GestorSolicitudes;

// Pruebas de integracion del gestor (arbol + cola + reglas de estado).
// Ejecutar desde la raiz del proyecto:
//   java -cp out PruebaSistema
public class PruebaSistema {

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

    // registra una solicitud valida de prueba
    private static Solicitud registrar(GestorSolicitudes g, String nombre) {
        return g.registrarSolicitud(nombre, TipoSolicitante.ESTUDIANTE,
            TipoRequerimiento.SOFTWARE, "Problema de " + nombre);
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

    public static void main(String[] args) {

        System.out.println("=== PRUEBAS DEL SISTEMA (GESTOR) ===");

        // ---------------- Casos limite: sistema vacio ----------------
        GestorSolicitudes vacio = new GestorSolicitudes();
        verificar("[Limite] Sistema vacio: total 0 y listado vacio",
            vacio.obtenerTotalSolicitudes() == 0 && vacio.listarSolicitudes().length == 0);
        verificar("[Limite] Atender siguiente sin pendientes devuelve null",
            vacio.atenderSiguiente() == null);
        verificar("[Limite] Contar y consultar por estado en sistema vacio",
            vacio.contarPorEstado(EstadoSolicitud.PENDIENTE) == 0
            && vacio.consultarPorEstado(EstadoSolicitud.PENDIENTE).length == 0);

        // ---------------- Registro ----------------
        GestorSolicitudes g = new GestorSolicitudes();
        Solicitud a = registrar(g, "Ana");
        Solicitud b = registrar(g, "Beto");
        Solicitud c = registrar(g, "Carla");
        verificar("[Normal] Registrar 3 solicitudes: total 3, todas PENDIENTE",
            a != null && b != null && c != null && g.obtenerTotalSolicitudes() == 3
            && a.getEstado() == EstadoSolicitud.PENDIENTE
            && b.getEstado() == EstadoSolicitud.PENDIENTE
            && c.getEstado() == EstadoSolicitud.PENDIENTE);
        verificar("[Normal] Los ID son unicos y de 6 digitos",
            a.getId() != b.getId() && a.getId() != c.getId() && b.getId() != c.getId()
            && a.getId() >= 100000 && a.getId() <= 999999);
        verificar("[Normal] Consultar por ID devuelve la solicitud correcta",
            g.buscarSolicitud(b.getId()) == b);

        // ---------------- Errores de registro y consulta ----------------
        verificar("[Error] Registrar con nombre vacio se rechaza",
            g.registrarSolicitud("  ", TipoSolicitante.PROFESOR, TipoRequerimiento.EQUIPOS, "x") == null);
        verificar("[Error] Registrar con descripcion vacia se rechaza",
            g.registrarSolicitud("Dario", TipoSolicitante.PROFESOR, TipoRequerimiento.EQUIPOS, "") == null);
        verificar("[Error] Registrar sin tipo de solicitante se rechaza",
            g.registrarSolicitud("Dario", null, TipoRequerimiento.EQUIPOS, "x") == null);
        verificar("[Error] Los registros rechazados no cambian el total (sigue en 3)",
            g.obtenerTotalSolicitudes() == 3);
        verificar("[Error] Consultar un ID inexistente devuelve null", g.buscarSolicitud(1) == null);

        // ---------------- Atencion (FIFO) ----------------
        Solicitud atendida = g.atenderSiguiente();
        verificar("[Normal] Atender siguiente entrega la primera registrada (FIFO) y la pasa a EN_ATENCION",
            atendida == a && a.getEstado() == EstadoSolicitud.EN_ATENCION);

        // ---------------- Transiciones de estado ----------------
        verificar("[Normal] EN_ATENCION -> RESUELTA se permite",
            g.cambiarEstado(a.getId(), EstadoSolicitud.RESUELTA) && a.getEstado() == EstadoSolicitud.RESUELTA);
        verificar("[Error] PENDIENTE -> RESUELTA se rechaza (primero debe atenderse)",
            !g.cambiarEstado(b.getId(), EstadoSolicitud.RESUELTA) && b.getEstado() == EstadoSolicitud.PENDIENTE);
        verificar("[Error] PENDIENTE -> EN_ATENCION con cambiarEstado se rechaza (solo con atender siguiente)",
            !g.cambiarEstado(b.getId(), EstadoSolicitud.EN_ATENCION) && b.getEstado() == EstadoSolicitud.PENDIENTE);
        verificar("[Error] Una solicitud RESUELTA no puede cambiar de estado",
            !g.cambiarEstado(a.getId(), EstadoSolicitud.PENDIENTE) && a.getEstado() == EstadoSolicitud.RESUELTA);
        verificar("[Error] Cambiar estado de un ID inexistente se rechaza",
            !g.cambiarEstado(1, EstadoSolicitud.RESUELTA));
        verificar("[Error] Cambiar a un estado nulo se rechaza",
            !g.cambiarEstado(b.getId(), null));

        // ---------------- Cancelaciones ----------------
        verificar("[Normal] Cancelar una solicitud PENDIENTE (Beto)",
            g.cancelarSolicitud(b.getId()) && b.getEstado() == EstadoSolicitud.CANCELADA);
        verificar("[Normal] La cancelada sale de la cola: atender siguiente entrega a Carla",
            g.atenderSiguiente() == c);
        verificar("[Normal] Cancelar una solicitud EN_ATENCION (Carla) con cambiarEstado",
            g.cambiarEstado(c.getId(), EstadoSolicitud.CANCELADA) && c.getEstado() == EstadoSolicitud.CANCELADA);
        verificar("[Error] Cancelar una solicitud RESUELTA se rechaza",
            !g.cancelarSolicitud(a.getId()) && a.getEstado() == EstadoSolicitud.RESUELTA);
        verificar("[Error] Cancelar una solicitud ya CANCELADA se rechaza",
            !g.cancelarSolicitud(b.getId()));
        verificar("[Error] Cancelar un ID inexistente se rechaza", !g.cancelarSolicitud(1));
        verificar("[Limite] Sin pendientes, atender siguiente devuelve null", g.atenderSiguiente() == null);

        // ---------------- Consultas por estado y resumen ----------------
        Solicitud d = registrar(g, "Diana");
        verificar("[Normal] Resumen: total 4 = 1 PENDIENTE + 0 EN_ATENCION + 1 RESUELTA + 2 CANCELADA",
            g.obtenerTotalSolicitudes() == 4
            && g.contarPorEstado(EstadoSolicitud.PENDIENTE) == 1
            && g.contarPorEstado(EstadoSolicitud.EN_ATENCION) == 0
            && g.contarPorEstado(EstadoSolicitud.RESUELTA) == 1
            && g.contarPorEstado(EstadoSolicitud.CANCELADA) == 2);

        Solicitud[] canceladas = g.consultarPorEstado(EstadoSolicitud.CANCELADA);
        boolean soloCanceladas = canceladas.length == 2 && ordenado(canceladas);
        for (Solicitud s : canceladas) {
            soloCanceladas = soloCanceladas && s.getEstado() == EstadoSolicitud.CANCELADA;
        }
        verificar("[Normal] Consultar CANCELADA devuelve 2 solicitudes, ordenadas por ID", soloCanceladas);
        verificar("[Normal] Consultar PENDIENTE devuelve solo a Diana",
            g.consultarPorEstado(EstadoSolicitud.PENDIENTE).length == 1
            && g.consultarPorEstado(EstadoSolicitud.PENDIENTE)[0] == d);
        verificar("[Error] Consultar con estado nulo devuelve arreglo vacio",
            g.consultarPorEstado(null).length == 0 && g.contarPorEstado(null) == 0);

        // ---------------- Volumen ----------------
        GestorSolicitudes grande = new GestorSolicitudes();
        Solicitud primera = null;
        int registradas = 0;
        for (int i = 0; i < 10000; i++) {
            Solicitud s = registrar(grande, "Usuario" + i);
            if (s != null) {
                registradas++;
                if (primera == null) {
                    primera = s;
                }
            }
        }
        verificar("[Limite] 10.000 registros: todos con ID unico y total 10.000",
            registradas == 10000 && grande.obtenerTotalSolicitudes() == 10000);
        Solicitud[] todas = grande.listarSolicitudes();
        verificar("[Limite] Listado de 10.000 completo y ordenado por ID (sin sort())",
            todas.length == 10000 && ordenado(todas));
        verificar("[Limite] Con 10.000 pendientes, atender siguiente sigue siendo la primera registrada",
            grande.atenderSiguiente() == primera);

        System.out.println("Resultado: " + (pruebas - fallas) + " de " + pruebas + " pruebas correctas.");
        System.exit(fallas == 0 ? 0 : 1);
    }
}
