package com.reviews.repository;

import com.reviews.model.ReviewComentario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ReviewComentarioRepository extends JpaRepository<ReviewComentario, Long> {
    List<ReviewComentario> findByProductoId(Long productoId);
    List<ReviewComentario> findByActivoTrue();
}