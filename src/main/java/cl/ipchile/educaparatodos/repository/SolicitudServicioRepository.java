package cl.ipchile.educaparatodos.repository;

import cl.ipchile.educaparatodos.entity.SolicitudServicio;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface SolicitudServicioRepository extends JpaRepository<SolicitudServicio, Long> {

    @Query("SELECT s FROM SolicitudServicio s WHERE s.estado = :estado ORDER BY s.fechaSolicitud DESC")
    List<SolicitudServicio> buscarPorEstado(@Param("estado") String estado);

    @Query("SELECT s FROM SolicitudServicio s WHERE s.adultoMayor.id = :adultoId ORDER BY s.fechaSolicitud DESC")
    List<SolicitudServicio> buscarPorAdulto(@Param("adultoId") Long adultoId);

    @Query("SELECT s FROM SolicitudServicio s WHERE s.tipoServicio = :tipo ORDER BY s.fechaSolicitud DESC")
    List<SolicitudServicio> buscarPorTipo(@Param("tipo") String tipo);

    @Modifying(clearAutomatically = true)
    @Query("UPDATE SolicitudServicio s SET s.estado = :nuevoEstado WHERE s.id = :id")
    int actualizarEstado(@Param("id") Long id, @Param("nuevoEstado") String nuevoEstado);
}
