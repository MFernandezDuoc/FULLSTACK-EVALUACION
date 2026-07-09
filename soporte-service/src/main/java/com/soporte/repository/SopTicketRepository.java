package main.java.com.soporte.repository;

import com.soporte.model.SopTicket;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface SopTicketRepository extends JpaRepository<SopTicket, Long> {
    
    List<SopTicket> findByClienteId(Long clienteId);
}