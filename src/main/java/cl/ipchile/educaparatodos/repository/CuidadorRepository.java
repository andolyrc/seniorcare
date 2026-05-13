package cl.ipchile.educaparatodos.repository;

import cl.ipchile.educaparatodos.entity.Cuidador;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface CuidadorRepository extends JpaRepository<Cuidador, Long> {

    @Query("SELECT c FROM Cuidador c WHERE c.disponible = true ORDER BY c.nombre ASC")
    List<Cuidador> buscarDisponibles();

    @Query("SELECT c FROM Cuidador c WHERE c.especialidad = :especialidad")
    List<Cuidador> buscarPorEspecialidad(@Param("especialidad") String especialidad);
}
