package com.envios.envios_service.service;

import com.envios.envios_service.model.Despacho;
import com.envios.envios_service.repository.DespachoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
public class DespachoService {

    @Autowired
    private DespachoRepository despachoRepository;

    public List<Despacho> findAll() {
        return despachoRepository.findAll();
    }

    public Optional<Despacho> findById(Long id) {
        return despachoRepository.findById(id);
    }

    @Transactional
    public Despacho save(Despacho despacho) {
        if (despacho.getSeguimientos() != null) {
            despacho.getSeguimientos().forEach(seguimiento -> seguimiento.setDespacho(despacho));
        }
        return despachoRepository.save(despacho);
    }

    @Transactional
    public Optional<Despacho> update(Long id, Despacho despachoDetails) {
        return despachoRepository.findById(id).map(despachoExistente -> {
            despachoExistente.setDireccionDestino(despachoDetails.getDireccionDestino());
            despachoExistente.setEstado(despachoDetails.getEstado());
            
            despachoExistente.getSeguimientos().clear();
            if (despachoDetails.getSeguimientos() != null) {
                despachoDetails.getSeguimientos().forEach(seguimiento -> {
                    seguimiento.setDespacho(despachoExistente);
                    despachoExistente.getSeguimientos().add(seguimiento);
                });
            }
            return despachoRepository.save(despachoExistente);
        });
    }

    @Transactional
    public boolean delete(Long id) {
        return despachoRepository.findById(id).map(despacho -> {
            despachoRepository.delete(despacho);
            return true;
        }).orElse(false);
    }
}