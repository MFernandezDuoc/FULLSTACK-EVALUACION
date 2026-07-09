package com.proveedores.proveedores_service.model; 

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import com.fasterxml.jackson.annotation.JsonIgnore;

@Entity
@Table(name = "prov_contactos")
@Data 
@NoArgsConstructor 
@AllArgsConstructor 
public class ContactoProveedor {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_contacto")
    private Long idContacto;

    @Column(name = "nombre_contacto", nullable = false, length = 100)
    private String nombreContacto;

    @Column(length = 20)
    private String telefono;

    @Column(length = 100)
    private String email;

    @ManyToOne
    @JoinColumn(name = "id_proveedor", nullable = false)
    @JsonIgnore 
    private Proveedor proveedor;
}