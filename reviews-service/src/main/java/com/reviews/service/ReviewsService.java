package com.reviews.service;

import com.reviews.model.ReviewCalificacion;
import com.reviews.model.ReviewComentario;
import com.reviews.repository.ReviewCalificacionRepository;
import com.reviews.repository.ReviewComentarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
public class ReviewsService {

    @Autowired
    private ReviewCalificacionRepository calificacionRepository;

    @Autowired
    private ReviewComentarioRepository comentarioRepository;

    // calificaciones

    public List<ReviewCalificacion> findAllCalificaciones() {
        return calificacionRepository.findAll();
    }

    public List<ReviewCalificacion> findCalificacionesByProducto(Long productoId) {
        return calificacionRepository.findByProductoId(productoId);
    }

    public List<ReviewCalificacion> findCalificacionesActivas() {
        return calificacionRepository.findByActivoTrue();
    }

    @Transactional
    public ReviewCalificacion saveCalificacion(ReviewCalificacion calificacion) {
        return calificacionRepository.save(calificacion);
    }

    public Optional<ReviewCalificacion> findCalificacionById(Long id) {
        return calificacionRepository.findById(id);
    }

    @Transactional
    public Optional<ReviewCalificacion> updateCalificacion(Long id, ReviewCalificacion nuevaCalificacion) {
        return calificacionRepository.findById(id).map(calificacionExistente -> {
            calificacionExistente.setCalificacion(nuevaCalificacion.getCalificacion());
            if (nuevaCalificacion.getActivo() != null) {
                calificacionExistente.setActivo(nuevaCalificacion.getActivo());
            }
            return calificacionRepository.save(calificacionExistente);
        });
    }

    // comentarios

    public List<ReviewComentario> findAllComentarios() {
        return comentarioRepository.findAll();
    }

    public List<ReviewComentario> findComentariosByProducto(Long productoId) {
        return comentarioRepository.findByProductoId(productoId);
    }

    public List<ReviewComentario> findComentariosActivos() {
        return comentarioRepository.findByActivoTrue();
    }

    @Transactional
    public ReviewComentario saveComentario(ReviewComentario comentario) {
        return comentarioRepository.save(comentario);
    }

    public Optional<ReviewComentario> findComentarioById(Long id) {
        return comentarioRepository.findById(id);
    }

    @Transactional
    public Optional<ReviewComentario> updateComentario(Long id, ReviewComentario nuevoComentario) {
        return comentarioRepository.findById(id).map(comentarioExistente -> {
            comentarioExistente.setComentario(nuevoComentario.getComentario());
            if (nuevoComentario.getActivo() != null) {
                comentarioExistente.setActivo(nuevoComentario.getActivo());
            }
            return comentarioRepository.save(comentarioExistente);
        });
    }
}