package com.utp.integrador.models;

import jakarta.persistence.*;
import lombok.*;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDate;

@Entity
@Table(name = "habito")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Habito {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idHabito;

    @Column(nullable = false, length = 100)
    private String nombreHabito;

    @Column(columnDefinition = "TEXT")
    private String descripcionHabito;

    @Column(nullable = false, length = 50)
    private String frecuencia;

    @Column(nullable = false)
    @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
    private LocalDate fechaInicio;

    @Column(nullable = false, length = 20)
    private String estadoHabito;

    @ManyToOne
    @JoinColumn(name = "id_usuario", nullable = false)
    private Usuario usuario;
}
