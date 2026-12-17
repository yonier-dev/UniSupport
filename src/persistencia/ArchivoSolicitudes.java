package persistencia;

import modelo.Solicitud;
import java.io.IOException;

public class ArchivoSolicitudes {

    private final String ruta;

    // Constructor
    public ArchivoSolicitudes() {
        this.ruta = "datos/solicitudes.csv";
    }

    // Guarda todas las solicitudes
    public void guardarSolicitudes(Solicitud[] solicitudes)
            throws IOException {
        // TODO: Implementar
    }

    // Recupera las solicitudes almacenadas
    public Solicitud[] cargarSolicitudes()
            throws IOException {
        // TODO: Implementar
        return null;
    }
}