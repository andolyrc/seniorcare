package cl.ipchile.educaparatodos.entity;

import jakarta.persistence.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "adultos_mayores")
public class AdultoMayor {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    private String nombre;
    private int edad;
    private String telefono;
    private String direccion;
    private String contactoEmergencia;
    private String telefonoEmergencia;
    private LocalDate fechaRegistro;

    @OneToMany(mappedBy = "adultoMayor", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<SolicitudServicio> solicitudes = new ArrayList<>();

    @OneToMany(mappedBy = "adultoMayor", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<RegistroSalud> registrosSalud = new ArrayList<>();

    @OneToMany(mappedBy = "adultoMayor", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Alerta> alertas = new ArrayList<>();

    public AdultoMayor() {}

    public AdultoMayor(String nombre, int edad, String telefono, String direccion,
                       String contactoEmergencia, String telefonoEmergencia, LocalDate fechaRegistro) {
        this.nombre = nombre;
        this.edad = edad;
        this.telefono = telefono;
        this.direccion = direccion;
        this.contactoEmergencia = contactoEmergencia;
        this.telefonoEmergencia = telefonoEmergencia;
        this.fechaRegistro = fechaRegistro;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public int getEdad() { return edad; }
    public void setEdad(int edad) { this.edad = edad; }

    public String getTelefono() { return telefono; }
    public void setTelefono(String telefono) { this.telefono = telefono; }

    public String getDireccion() { return direccion; }
    public void setDireccion(String direccion) { this.direccion = direccion; }

    public String getContactoEmergencia() { return contactoEmergencia; }
    public void setContactoEmergencia(String contactoEmergencia) { this.contactoEmergencia = contactoEmergencia; }

    public String getTelefonoEmergencia() { return telefonoEmergencia; }
    public void setTelefonoEmergencia(String telefonoEmergencia) { this.telefonoEmergencia = telefonoEmergencia; }

    public LocalDate getFechaRegistro() { return fechaRegistro; }
    public void setFechaRegistro(LocalDate fechaRegistro) { this.fechaRegistro = fechaRegistro; }

    public List<SolicitudServicio> getSolicitudes() { return solicitudes; }
    public void setSolicitudes(List<SolicitudServicio> solicitudes) { this.solicitudes = solicitudes; }

    public List<RegistroSalud> getRegistrosSalud() { return registrosSalud; }
    public void setRegistrosSalud(List<RegistroSalud> registrosSalud) { this.registrosSalud = registrosSalud; }

    public List<Alerta> getAlertas() { return alertas; }
    public void setAlertas(List<Alerta> alertas) { this.alertas = alertas; }
}
