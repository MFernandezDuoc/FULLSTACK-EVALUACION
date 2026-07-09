package com.pagos.pagos_service.service;

import com.pagos.pagos_service.model.Transaccion;
import com.pagos.pagos_service.repository.TransaccionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
public class TransaccionService {

    @Autowired
    private TransaccionRepository transaccionRepository;

    public List<Transaccion> findAll() {
        return transaccionRepository.findAll();
    }

    public Optional<Transaccion> findById(Long id) {
        return transaccionRepository.findById(id);
    }

    @Transactional
    public Transaccion save(Transaccion transaccion) {
        if (transaccion.getMetodos() != null) {
            transaccion.getMetodos().forEach(metodo -> metodo.setTransaccion(transaccion));
        }
        return transaccionRepository.save(transaccion);
    }

    @Transactional
    public Optional<Transaccion> update(Long id, Transaccion transaccionDetails) {
        return transaccionRepository.findById(id).map(transaccionExistente -> {
            transaccionExistente.setMonto(transaccionDetails.getMonto());
            transaccionExistente.setEstado(transaccionDetails.getEstado());
            
            transaccionExistente.getMetodos().clear();
            if (transaccionDetails.getMetodos() != null) {
                transaccionDetails.getMetodos().forEach(metodo -> {
                    metodo.setTransaccion(transaccionExistente);
                    transaccionExistente.getMetodos().add(metodo);
                });
            }
            return transaccionRepository.save(transaccionExistente);
        });
    }

    @Transactional
    public boolean delete(Long id) {
        return transaccionRepository.findById(id).map(transaccion -> {
            transaccionRepository.delete(transaccion);
            return true;
        }).orElse(false);
    }
}