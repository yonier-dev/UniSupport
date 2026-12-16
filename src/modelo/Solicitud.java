package modelo;

import java.time.LocalDateTime;
import java.util.Random;

public class Solicitud {

    // pongo final ya que esos no van a cambiar, en nuestro sistema no buscamos eso
    private final int id;
    private final LocalDateTime fechaRegistro;
    private final String solicitante;
    private final TipoSolicitante tipoSolicitante;
    private final TipoRequerimiento tipoRequerimiento;
    private final String descripcion;
    private EstadoSolicitud estado;

    public Solicitud(int id, LocalDateTime fechaRegistro, String solicitante, TipoSolicitante tipoSolicitante,
            TipoRequerimiento tipoRequerimiento, String descripcion, EstadoSolicitud estado) {
        this.id = generarId();
        this.fechaRegistro = LocalDateTime.now();
        this.solicitante = solicitante;
        this.tipoSolicitante = tipoSolicitante;
        this.tipoRequerimiento = tipoRequerimiento;
        this.descripcion = descripcion;
        this.estado = EstadoSolicitud.PENDIENTE;
    }

    public int getId() {
        return id;
    }

    public LocalDateTime getFechaRegistro() {
        return fechaRegistro;
    }

    public String getSolicitante() {
        return solicitante;
    }

    public TipoSolicitante getTipoSolicitante() {
        return tipoSolicitante;
    }

    public TipoRequerimiento getTipoRequerimiento() {
        return tipoRequerimiento;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public EstadoSolicitud getEstado() {
        return estado;
    }

    public void setEstado(EstadoSolicitud estado) {
        this.estado = estado;
    }

    private int generarId() {
        Random random = new Random();
        return 100000 + random.nextInt(900000);
    }

    public void mostrarSolicitud() {
        System.out.println(
            "| ID: " + this.getId() +
            " | Solicitante: " + this.getSolicitante() +
            " | Tipo: " + this.getTipoSolicitante() +
            " | Requerimiento: " + this.getTipoRequerimiento() +
            " | Descripcion: " + this.getDescripcion() +
            " | Fecha: " + this.getFechaRegistro() +
            " | Estado: " + this.getEstado() + " |"
        );
    }

}

