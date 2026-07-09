package com.pagos.pagos_service.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "pag_transacciones")
public class Transaccion {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotNull(message = "El monto no puede ser nulo")
    @Column(name = "monto", nullable = false)
    private Double monto;

    @NotNull(message = "El estado no puede ser nulo")
    @Size(max = 50, message = "El estado no puede superar los 50 caracteres")
    @Column(name = "estado", nullable = false, length = 50)
    private String estado;

    
    @OneToMany(mappedBy = "transaccion", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Metodos> metodos = new ArrayList<>();
}