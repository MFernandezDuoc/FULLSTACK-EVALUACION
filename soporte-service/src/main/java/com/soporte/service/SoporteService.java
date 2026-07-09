package main.java.com.soporte.service;

import com.soporte.model.SopHistorial;
import com.soporte.model.SopTicket;
import com.soporte.repository.SopHistorialRepository;
import com.soporte.repository.SopTicketRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
public class SoporteService {

    @Autowired
    private SopTicketRepository sopTicketRepository;

    @Autowired
    private SopHistorialRepository sopHistorialRepository;

    public List<SopTicket> findAllTickets() {
        return sopTicketRepository.findAll();
    }

    @Transactional
    public SopTicket saveTicket(SopTicket ticket) {
        return sopTicketRepository.save(ticket);
    }

    public List<SopTicket> findTicketsByClienteId(Long clienteId) {
        return sopTicketRepository.findByClienteId(clienteId);
    }

    public Optional<SopTicket> findTicketById(Long id) {
        return sopTicketRepository.findById(id);
    }

    @Transactional
    public Optional<SopHistorial> addHistorial(Long ticketId, SopHistorial historial) {
        return sopTicketRepository.findById(ticketId).map(ticket -> {
            historial.setTicket(ticket);
            return sopHistorialRepository.save(historial);
        });
    }

    public List<SopHistorial> findHistorialByTicketId(Long ticketId) {
        return sopHistorialRepository.findByTicketId(ticketId);
    }
}