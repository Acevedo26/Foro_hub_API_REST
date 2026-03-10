package com.alura.forohub.dto;

import com.alura.forohub.model.StatusTopico;
import com.alura.forohub.model.Topico;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDateTime;

// ============ AUTH DTOs ============
public class DatosDto {

    public record DatosAutenticacion(
            @NotBlank String email,
            @NotBlank String contrasena
    ) {}

    public record DatosTokenJWT(String token) {}

    // ============ TOPICO DTOs ============

    public record DatosRegistroTopico(
            @NotBlank(message = "El título es obligatorio")
            String titulo,

            @NotBlank(message = "El mensaje es obligatorio")
            String mensaje,

            @NotNull(message = "El id del autor es obligatorio")
            Long autorId,

            @NotNull(message = "El id del curso es obligatorio")
            Long cursoId
    ) {}

    public record DatosActualizacionTopico(
            String titulo,
            String mensaje,
            StatusTopico status
    ) {}

    public record DatosListadoTopico(
            Long id,
            String titulo,
            String mensaje,
            LocalDateTime fechaCreacion,
            StatusTopico status,
            String autor,
            String curso
    ) {
        public DatosListadoTopico(Topico topico) {
            this(
                    topico.getId(),
                    topico.getTitulo(),
                    topico.getMensaje(),
                    topico.getFechaCreacion(),
                    topico.getStatus(),
                    topico.getAutor().getNombre(),
                    topico.getCurso().getNombre()
            );
        }
    }

    public record DatosDetalleTopico(
            Long id,
            String titulo,
            String mensaje,
            LocalDateTime fechaCreacion,
            StatusTopico status,
            String autor,
            String curso,
            String categoriaCurso
    ) {
        public DatosDetalleTopico(Topico topico) {
            this(
                    topico.getId(),
                    topico.getTitulo(),
                    topico.getMensaje(),
                    topico.getFechaCreacion(),
                    topico.getStatus(),
                    topico.getAutor().getNombre(),
                    topico.getCurso().getNombre(),
                    topico.getCurso().getCategoria()
            );
        }
    }
}
