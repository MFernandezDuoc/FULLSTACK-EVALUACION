package com.clientes.model;

import jakarta.persistence.*;
import java.util.List;

@Entity
@Table(name = "cli_clientes")
public class Cliente {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

   
    private String nombre;
    private String apellidos;
    private String rut;
    private String email;
    private String telefono;

    
    @OneToMany(mappedBy = "cliente", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Direcciones> direcciones;


}
