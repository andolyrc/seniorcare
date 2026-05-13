package cl.ipchile.educaparatodos.entity;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "registros_salud")
public class RegistroSalud {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "adulto_mayor_id", nullable = false)
    private AdultoMayor adultoMayor;

    private String presionArterial;
    private int frecuenciaCardiaca;
    private double peso;
    private double temperatura;
    private String observaciones;
    private LocalDate fecha;

    public RegistroSalud() {}

    public RegistroSalud(AdultoMayor adultoMayor, String presionArterial, int frecuenciaCardiaca,
                          double peso, double temperatura, String observaciones, LocalDate fecha) {
        this.adultoMayor = adultoMayor;
        this.presionArterial = presionArterial;
        this.frecuenciaCardiaca = frecuenciaCardiaca;
        this.peso = peso;
        this.temperatura = temperatura;
        this.observaciones = observaciones;
        this.fecha = fecha;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public AdultoMayor getAdultoMayor() { return adultoMayor; }
    public void setAdultoMayor(AdultoMayor adultoMayor) { this.adultoMayor = adultoMayor; }

    public String getPresionArterial() { return presionArterial; }
    public void setPresionArterial(String presionArterial) { this.presionArterial = presionArterial; }

    public int getFrecuenciaCardiaca() { return frecuenciaCardiaca; }
    public void setFrecuenciaCardiaca(int frecuenciaCardiaca) { this.frecuenciaCardiaca = frecuenciaCardiaca; }

    public double getPeso() { return peso; }
    public void setPeso(double peso) { this.peso = peso; }

    public double getTemperatura() { return temperatura; }
    public void setTemperatura(double temperatura) { this.temperatura = temperatura; }

    public String getObservaciones() { return observaciones; }
    public void setObservaciones(String observaciones) { this.observaciones = observaciones; }

    public LocalDate getFecha() { return fecha; }
    public void setFecha(LocalDate fecha) { this.fecha = fecha; }
}
