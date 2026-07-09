package com.cupones.cupones_service.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "cup_codigos")
public class Cupon {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_cupon")
    private Long idCupon;

    @NotNull
    @Size(max = 50)
    @Column(unique = true, nullable = false, length = 50)
    private String codigo;

    @NotNull
    @Column(name = "descuento_porcentaje", nullable = false)
    private Integer descuentoPorcentaje;

    @NotNull
    @Column(name = "fecha_expiracion", nullable = false)
    private LocalDate fechaExpiracion;

    @NotNull
    @Column(nullable = false)
    private Boolean activo = true;

    @OneToMany(mappedBy = "cupon", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<UsoCupon> usos = new ArrayList<>();
}