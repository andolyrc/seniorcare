package cl.ipchile.educaparatodos.repository;

import cl.ipchile.educaparatodos.entity.RegistroSalud;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface RegistroSaludRepository extends JpaRepository<RegistroSalud, Long> {

    @Query("SELECT r FROM RegistroSalud r WHERE r.adultoMayor.id = :adultoId ORDER BY r.fecha DESC")
    List<RegistroSalud> buscarPorAdulto(@Param("adultoId") Long adultoId);

    @Query("SELECT r FROM RegistroSalud r ORDER BY r.fecha DESC")
    List<RegistroSalud> buscarTodosOrdenados();
}
