package cl.ipchile.educaparatodos.repository;

import cl.ipchile.educaparatodos.entity.AdultoMayor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface AdultoMayorRepository extends JpaRepository<AdultoMayor, Long> {

    @Query("SELECT a FROM AdultoMayor a WHERE LOWER(a.nombre) LIKE LOWER(CONCAT('%', :nombre, '%'))")
    List<AdultoMayor> buscarPorNombre(@Param("nombre") String nombre);

    @Query("SELECT a FROM AdultoMayor a WHERE a.edad >= :edadMinima ORDER BY a.edad DESC")
    List<AdultoMayor> buscarPorEdadMinima(@Param("edadMinima") int edadMinima);

    @Query("SELECT a FROM AdultoMayor a ORDER BY a.fechaRegistro DESC")
    List<AdultoMayor> buscarOrdenadosPorFecha();
}
