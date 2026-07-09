package com.cupones.cupones_service.service;

import com.cupones.cupones_service.model.Cupon;
import com.cupones.cupones_service.repository.CuponRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
public class CuponService {

    @Autowired
    private CuponRepository cuponRepository;

    public List<Cupon> findAll() {
        return cuponRepository.findAll();
    }

    public Optional<Cupon> findById(Long id) {
        return cuponRepository.findById(id);
    }

    public Optional<Cupon> findByCodigo(String codigo) {
        return cuponRepository.findByCodigo(codigo);
    }

    @Transactional
    public Cupon save(Cupon cupon) {
        if (cupon.getUsos() != null) {
            cupon.getUsos().forEach(uso -> uso.setCupon(cupon));
        }
        return cuponRepository.save(cupon);
    }

    @Transactional
    public Optional<Cupon> update(Long id, Cupon cuponDetails) {
        return cuponRepository.findById(id).map(cuponExistente -> {
            cuponExistente.setCodigo(cuponDetails.getCodigo());
            cuponExistente.setDescuentoPorcentaje(cuponDetails.getDescuentoPorcentaje());
            cuponExistente.setFechaExpiracion(cuponDetails.getFechaExpiracion());
            cuponExistente.setActivo(cuponDetails.getActivo());
            
            cuponExistente.getUsos().clear();
            if (cuponDetails.getUsos() != null) {
                cuponDetails.getUsos().forEach(uso -> {
                    uso.setCupon(cuponExistente);
                    cuponExistente.getUsos().add(uso);
                });
            }
            return cuponRepository.save(cuponExistente);
        });
    }

    @Transactional
    public boolean delete(Long id) {
        return cuponRepository.findById(id).map(cupon -> {
            cuponRepository.delete(cupon);
            return true;
        }).orElse(false);
    }
}