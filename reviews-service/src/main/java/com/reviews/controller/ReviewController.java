package com.reviews.controller;

import com.reviews.model.ReviewCalificacion;
import com.reviews.model.ReviewComentario;
import com.reviews.service.ReviewsService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/reviews")
public class ReviewController {

    @Autowired
    private ReviewsService reviewsService;

    @GetMapping("/health")
    public String health() {
        return "reviews-service OK";
    }

    // COMENTARIOS

    @GetMapping("/comentarios")
    public List<ReviewComentario> listarComentarios() {
        return reviewsService.findComentariosActivos();
    }

    @PostMapping("/comentarios")
    public ResponseEntity<ReviewComentario> crearComentario(@Valid @RequestBody ReviewComentario comentario) {
        ReviewComentario guardado = reviewsService.saveComentario(comentario);
        return ResponseEntity.status(HttpStatus.CREATED).body(guardado);
    }

    @GetMapping("/comentarios/producto/{productoId}")
    public List<ReviewComentario> obtenerComentariosPorProducto(@PathVariable Long productoId) {
        return reviewsService.findComentariosByProducto(productoId);
    }

    @PutMapping("/comentarios/{id}")
    public ResponseEntity<ReviewComentario> actualizarComentario(@PathVariable Long id, @Valid @RequestBody ReviewComentario comentario) {
        return reviewsService.updateComentario(id, comentario)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.status(HttpStatus.NOT_FOUND).build());
    }

    // CALIFICACIONES

    @GetMapping("/calificaciones")
    public List<ReviewCalificacion> listarCalificaciones() {
        return reviewsService.findCalificacionesActivas();
    }

    @PostMapping("/calificaciones")
    public ResponseEntity<ReviewCalificacion> crearCalificacion(@Valid @RequestBody ReviewCalificacion calificacion) {
        ReviewCalificacion guardada = reviewsService.saveCalificacion(calificacion);
        return ResponseEntity.status(HttpStatus.CREATED).body(guardada);
    }

    @GetMapping("/calificaciones/producto/{productoId}")
    public List<ReviewCalificacion> obtenerCalificacionesPorProducto(@PathVariable Long productoId) {
        return reviewsService.findCalificacionesByProducto(productoId);
    }

    @PutMapping("/calificaciones/{id}")
    public ResponseEntity<ReviewCalificacion> actualizarCalificacion(@PathVariable Long id, @Valid @RequestBody ReviewCalificacion calificacion) {
        return reviewsService.updateCalificacion(id, calificacion)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.status(HttpStatus.NOT_FOUND).build());
    }
}