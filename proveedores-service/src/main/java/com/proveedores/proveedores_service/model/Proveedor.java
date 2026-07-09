package com.proveedores.proveedores_service.model; 

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import java.util.List;

@Entity
@Table(name = "prov_proveedores")
@Data 
@NoArgsConstructor 
@AllArgsConstructor 
public class Proveedor {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_proveedor")
    private Long idProveedor;

    @Column(unique = true, nullable = false, length = 20)
    private String rut;

    @Column(name = "nombre_empresa", nullable = false, length = 100)
    private String nombreEmpresa;

    private String direccion;

    private Boolean estado = true;

    
    @OneToMany(mappedBy = "proveedor", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<ContactoProveedor> contactos;
}