package med.voll.api.domain.topico;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.UUID;

public interface TopicoRepository extends JpaRepository<TopicoEntity, UUID> {

    @Query("""
           SELECT t FROM TopicoEntity t
           WHERE LOWER(t.titulo) LIKE LOWER(CONCAT('%', COALESCE(:titulo, ''), '%'))
           AND LOWER(t.curso) LIKE LOWER(CONCAT('%', COALESCE(:curso, ''), '%'))
           AND (:estado IS NULL OR t.estado = :estado)
           """)
    Page<TopicoEntity> findAllWithFilters(
            @Param("titulo") String titulo,
            @Param("curso") String curso,
            @Param("estado") Boolean estado,
            Pageable pageable
    );

    @Query("""
           SELECT t FROM TopicoEntity t
           WHERE LOWER(t.titulo) LIKE LOWER(CONCAT('%', COALESCE(:titulo, ''), '%'))
           AND LOWER(t.curso) LIKE LOWER(CONCAT('%', COALESCE(:curso, ''), '%'))
           AND (:estado IS NULL OR t.estado = :estado)
           """)
    List<TopicoEntity> findAllWithFiltersList(
            @Param("titulo") String titulo,
            @Param("curso") String curso,
            @Param("estado") Boolean estado
    );

}