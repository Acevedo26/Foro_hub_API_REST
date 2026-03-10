package com.alura.forohub.repository;

import com.alura.forohub.model.Topico;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Optional;

public interface TopicoRepository extends JpaRepository<Topico, Long> {

    boolean existsByTituloAndMensaje(String titulo, String mensaje);

    @Query("""
        SELECT t FROM Topico t
        JOIN FETCH t.autor
        JOIN FETCH t.curso
        ORDER BY t.fechaCreacion ASC
    """)
    Page<Topico> findAllOrdenadosPorFecha(Pageable pageable);

    @Query("""
        SELECT t FROM Topico t
        JOIN FETCH t.autor
        JOIN FETCH t.curso
        WHERE t.curso.nombre = :nombreCurso
        AND YEAR(t.fechaCreacion) = :anio
    """)
    Page<Topico> findByCursoYAnio(
            @Param("nombreCurso") String nombreCurso,
            @Param("anio") int anio,
            Pageable pageable
    );

    @Query("""
        SELECT t FROM Topico t
        JOIN FETCH t.autor
        JOIN FETCH t.curso
        WHERE t.id = :id
    """)
    Optional<Topico> findByIdConRelaciones(@Param("id") Long id);
}
