package com.pagos.pagos_service.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "pag_metodos")
public class Metodos {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotNull(message = "El tipo de método no puede ser nulo")
    @Size(max = 50, message = "El tipo no puede superar los 50 caracteres")
    @Column(name = "tipo", nullable = false, length = 50)
    private String tipo;

    @Size(max = 100, message = "Los detalles no pueden superar los 100 caracteres")
    @Column(name = "detalles", length = 100)
    private String detalles;

    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "transaccion_id", nullable = false)
    @JsonIgnoreProperties("metodos") 
    private Transaccion transaccion;
}