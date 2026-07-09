package com.proveedores.proveedores_service.repository;

import com.proveedores.proveedores_service.model.Proveedor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;


@Repository
public interface ProveedorRepository extends JpaRepository<Proveedor, Long> {
   
}