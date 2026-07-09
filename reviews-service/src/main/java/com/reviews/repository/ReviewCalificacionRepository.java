package com.reviews.repository;

import com.reviews.model.ReviewCalificacion;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ReviewCalificacionRepository extends JpaRepository<ReviewCalificacion, Long> {
    List<ReviewCalificacion> findByProductoId(Long productoId);
    List<ReviewCalificacion> findByActivoTrue();
}