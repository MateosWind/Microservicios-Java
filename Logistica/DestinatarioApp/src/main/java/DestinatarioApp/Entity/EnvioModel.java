package DestinatarioApp.Entity;

import java.time.Instant;

public class EnvioModel {
    private Long id;
    private Instant fechaCreacion;
    private String estado;
    private String descripcion;

    public Long getId() {
        return id;
    }

    public EnvioModel() {
    }

    public EnvioModel(Long id, Instant fechaCreacion, String estado, String descripcion, Long destinatarioId) {
        this.id = id;
        this.fechaCreacion = fechaCreacion;
        this.estado = estado;
        this.descripcion = descripcion;
        this.destinatarioId = destinatarioId;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Instant getFechaCreacion() {
        return fechaCreacion;
    }

    public void setFechaCreacion(Instant fechaCreacion) {
        this.fechaCreacion = fechaCreacion;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public Long getDestinatarioId() {
        return destinatarioId;
    }

    public void setDestinatarioId(Long destinatarioId) {
        this.destinatarioId = destinatarioId;
    }

    private Long destinatarioId;
}