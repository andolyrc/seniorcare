package cl.ipchile.educaparatodos.entity;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "solicitudes_servicio")
public class SolicitudServicio {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "adulto_mayor_id", nullable = false)
    private AdultoMayor adultoMayor;

    @ManyToOne
    @JoinColumn(name = "cuidador_id")
    private Cuidador cuidador;

    private String tipoServicio;
    private String descripcion;
    private String estado;
    private LocalDate fechaSolicitud;

    public SolicitudServicio() {}

    public SolicitudServicio(AdultoMayor adultoMayor, String tipoServicio,
                              String descripcion, String estado, LocalDate fechaSolicitud) {
        this.adultoMayor = adultoMayor;
        this.tipoServicio = tipoServicio;
        this.descripcion = descripcion;
        this.estado = estado;
        this.fechaSolicitud = fechaSolicitud;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public AdultoMayor getAdultoMayor() { return adultoMayor; }
    public void setAdultoMayor(AdultoMayor adultoMayor) { this.adultoMayor = adultoMayor; }

    public Cuidador getCuidador() { return cuidador; }
    public void setCuidador(Cuidador cuidador) { this.cuidador = cuidador; }

    public String getTipoServicio() { return tipoServicio; }
    public void setTipoServicio(String tipoServicio) { this.tipoServicio = tipoServicio; }

    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }

    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }

    public LocalDate getFechaSolicitud() { return fechaSolicitud; }
    public void setFechaSolicitud(LocalDate fechaSolicitud) { this.fechaSolicitud = fechaSolicitud; }
}
