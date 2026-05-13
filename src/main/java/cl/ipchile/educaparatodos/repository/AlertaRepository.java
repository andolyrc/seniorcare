package cl.ipchile.educaparatodos.repository;

import cl.ipchile.educaparatodos.entity.Alerta;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface AlertaRepository extends JpaRepository<Alerta, Long> {

    @Query("SELECT a FROM Alerta a WHERE a.leida = false ORDER BY a.fechaAlerta DESC")
    List<Alerta> buscarNoLeidas();

    @Query("SELECT a FROM Alerta a WHERE a.adultoMayor.id = :adultoId ORDER BY a.fechaAlerta DESC")
    List<Alerta> buscarPorAdulto(@Param("adultoId") Long adultoId);

    @Query("SELECT a FROM Alerta a WHERE a.tipo = :tipo ORDER BY a.fechaAlerta DESC")
    List<Alerta> buscarPorTipo(@Param("tipo") String tipo);

    @Modifying(clearAutomatically = true)
    @Query("UPDATE Alerta a SET a.leida = true WHERE a.id = :id")
    int marcarComoLeida(@Param("id") Long id);

    @Modifying(clearAutomatically = true)
    @Query("UPDATE Alerta a SET a.leida = true WHERE a.leida = false")
    int marcarTodasComoLeidas();
}
