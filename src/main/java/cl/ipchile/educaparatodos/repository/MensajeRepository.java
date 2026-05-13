package cl.ipchile.educaparatodos.repository;

import cl.ipchile.educaparatodos.entity.Mensaje;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface MensajeRepository extends JpaRepository<Mensaje, Long> {

    @Query("SELECT m FROM Mensaje m WHERE m.adultoMayor.id = :adultoId AND m.cuidador.id = :cuidadorId ORDER BY m.fecha ASC, m.id ASC")
    List<Mensaje> buscarConversacion(@Param("adultoId") Long adultoId, @Param("cuidadorId") Long cuidadorId);

    @Query("SELECT DISTINCT m.adultoMayor.id FROM Mensaje m WHERE m.cuidador.id = :cuidadorId")
    List<Long> adultosConMensajes(@Param("cuidadorId") Long cuidadorId);

    @Query("SELECT m FROM Mensaje m WHERE m.adultoMayor.id = :adultoId ORDER BY m.fecha DESC")
    List<Mensaje> buscarPorAdulto(@Param("adultoId") Long adultoId);
}
