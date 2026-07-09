package main.java.com.soporte.repository;

import com.soporte.model.SopHistorial;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface SopHistorialRepository extends JpaRepository<SopHistorial, Long> {
    
    List<SopHistorial> findByTicketId(Long ticketId);
}