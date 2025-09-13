package enviosApp.Entity;


import jakarta.persistence.*;

import java.time.Instant;

@Entity
@Table(name= "envios")
public class EnvioEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Instant fechaCreacion;

    @Enumerated(EnumType.STRING)
    private EstadoEnvio estado;
    @Column(length = 500)
    private String descripcion;

    private Long destinatarioId;

    public Long getDestinatarioId() {
        return destinatarioId;
    }

    public void setDestinatarioId(Long destinatarioId) {
        this.destinatarioId = destinatarioId;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public EstadoEnvio getEstado() {
        return estado;
    }

    public void setEstado(EstadoEnvio estado) {
        this.estado = estado;
    }

    public Instant getFechaCreacion() {
        return fechaCreacion;
    }

    public void setFechaCreacion(Instant fechaCreacion) {
        this.fechaCreacion = fechaCreacion;
    }

    public EnvioEntity() {
    }

    public EnvioEntity(Long id, Instant fechaCreacion, EstadoEnvio estado, String descripcion, Long destinatarioId) {
        this.id = id;
        this.fechaCreacion = fechaCreacion;
        this.estado = estado;
        this.descripcion = descripcion;
        this.destinatarioId = destinatarioId;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

}

