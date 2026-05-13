package cl.ipchile.educaparatodos.entity;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "alertas")
public class Alerta {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "adulto_mayor_id", nullable = false)
    private AdultoMayor adultoMayor;

    private String tipo;
    private String mensaje;
    private LocalDate fechaAlerta;
    private boolean leida;

    public Alerta() {}

    public Alerta(AdultoMayor adultoMayor, String tipo, String mensaje, LocalDate fechaAlerta) {
        this.adultoMayor = adultoMayor;
        this.tipo = tipo;
        this.mensaje = mensaje;
        this.fechaAlerta = fechaAlerta;
        this.leida = false;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public AdultoMayor getAdultoMayor() { return adultoMayor; }
    public void setAdultoMayor(AdultoMayor adultoMayor) { this.adultoMayor = adultoMayor; }

    public String getTipo() { return tipo; }
    public void setTipo(String tipo) { this.tipo = tipo; }

    public String getMensaje() { return mensaje; }
    public void setMensaje(String mensaje) { this.mensaje = mensaje; }

    public LocalDate getFechaAlerta() { return fechaAlerta; }
    public void setFechaAlerta(LocalDate fechaAlerta) { this.fechaAlerta = fechaAlerta; }

    public boolean isLeida() { return leida; }
    public void setLeida(boolean leida) { this.leida = leida; }
}
