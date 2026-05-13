package cl.ipchile.educaparatodos.entity;

import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "cuidadores")
public class Cuidador {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    private String nombre;
    private String especialidad;
    private String telefono;
    private String email;
    private boolean disponible;

    @OneToMany(mappedBy = "cuidador")
    private List<SolicitudServicio> solicitudes = new ArrayList<>();

    public Cuidador() {}

    public Cuidador(String nombre, String especialidad, String telefono, String email, boolean disponible) {
        this.nombre = nombre;
        this.especialidad = especialidad;
        this.telefono = telefono;
        this.email = email;
        this.disponible = disponible;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getEspecialidad() { return especialidad; }
    public void setEspecialidad(String especialidad) { this.especialidad = especialidad; }

    public String getTelefono() { return telefono; }
    public void setTelefono(String telefono) { this.telefono = telefono; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public boolean isDisponible() { return disponible; }
    public void setDisponible(boolean disponible) { this.disponible = disponible; }

    public List<SolicitudServicio> getSolicitudes() { return solicitudes; }
    public void setSolicitudes(List<SolicitudServicio> solicitudes) { this.solicitudes = solicitudes; }
}
