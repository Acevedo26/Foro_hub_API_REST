package com.alura.forohub.controller;

import com.alura.forohub.dto.DatosDto.*;
import com.alura.forohub.model.Topico;
import com.alura.forohub.repository.CursoRepository;
import com.alura.forohub.repository.TopicoRepository;
import com.alura.forohub.repository.UsuarioRepository;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.*;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.*;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.util.UriComponentsBuilder;

@RestController
@RequestMapping("/topicos")
@SecurityRequirement(name = "bearer-key")
@Tag(name = "Tópicos", description = "CRUD de tópicos del foro")
public class TopicoController {

    @Autowired
    private TopicoRepository topicoRepository;

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Autowired
    private CursoRepository cursoRepository;

    // ───── CREATE ─────
    @PostMapping
    @Transactional
    @Operation(summary = "Registrar un nuevo tópico")
    public ResponseEntity<DatosDetalleTopico> registrar(
            @RequestBody @Valid DatosRegistroTopico datos,
            UriComponentsBuilder uriBuilder) {

        // Regla de negocio: no duplicados
        if (topicoRepository.existsByTituloAndMensaje(datos.titulo(), datos.mensaje())) {
            return ResponseEntity.status(HttpStatus.CONFLICT).build();
        }

        var autor = usuarioRepository.findById(datos.autorId())
                .orElseThrow(() -> new IllegalArgumentException("Autor no encontrado"));

        var curso = cursoRepository.findById(datos.cursoId())
                .orElseThrow(() -> new IllegalArgumentException("Curso no encontrado"));

        var topico = new Topico(datos.titulo(), datos.mensaje(), autor, curso);
        topicoRepository.save(topico);

        var uri = uriBuilder.path("/topicos/{id}").buildAndExpand(topico.getId()).toUri();
        return ResponseEntity.created(uri).body(new DatosDetalleTopico(topico));
    }

    // ───── READ ALL ─────
    @GetMapping
    @Operation(summary = "Listar todos los tópicos (ordenados por fecha, paginados)")
    public ResponseEntity<Page<DatosListadoTopico>> listar(
            @PageableDefault(size = 10, sort = "fechaCreacion", direction = Sort.Direction.ASC)
            Pageable paginacion,
            @RequestParam(required = false) String curso,
            @RequestParam(required = false) Integer anio) {

        Page<Topico> page;

        if (curso != null && anio != null) {
            page = topicoRepository.findByCursoYAnio(curso, anio, paginacion);
        } else {
            page = topicoRepository.findAllOrdenadosPorFecha(paginacion);
        }

        return ResponseEntity.ok(page.map(DatosListadoTopico::new));
    }

    // ───── READ ONE ─────
    @GetMapping("/{id}")
    @Operation(summary = "Obtener detalle de un tópico por ID")
    public ResponseEntity<DatosDetalleTopico> detalle(@PathVariable Long id) {
        var topico = topicoRepository.findByIdConRelaciones(id)
                .orElse(null);

        if (topico == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(new DatosDetalleTopico(topico));
    }

    // ───── UPDATE ─────
    @PutMapping("/{id}")
    @Transactional
    @Operation(summary = "Actualizar un tópico existente")
    public ResponseEntity<DatosDetalleTopico> actualizar(
            @PathVariable Long id,
            @RequestBody @Valid DatosActualizacionTopico datos) {

        var optionalTopico = topicoRepository.findByIdConRelaciones(id);
        if (optionalTopico.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        var topico = optionalTopico.get();
        topico.actualizar(datos.titulo(), datos.mensaje(), datos.status());

        return ResponseEntity.ok(new DatosDetalleTopico(topico));
    }

    // ───── DELETE ─────
    @DeleteMapping("/{id}")
    @Transactional
    @Operation(summary = "Eliminar un tópico por ID")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        if (!topicoRepository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }

        topicoRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
