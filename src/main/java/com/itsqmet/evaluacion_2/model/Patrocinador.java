package com.itsqmet.evaluacion_2.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;

import java.util.List;

@Entity
@Table(name = "patrocinador")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Patrocinador {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "La empresa es obligatoria")
    @Size(min = 2, max = 100, message = "La empresa debe tener entre 2 y 100 caracteres")
    private String empresa;

    @NotBlank(message = "El sector es obligatorio")
    private String sector;

    @NotNull(message = "El monto de aporte es obligatorio")
    @PositiveOrZero(message = "El monto debe ser mayor o igual a 0")
    private Double montoAporte;

    @JsonIgnore
    @ManyToMany
    @JoinTable(
            name = "patrocinador_evento",
            joinColumns = @JoinColumn(name = "patrocinador_id"),
            inverseJoinColumns = @JoinColumn(name = "evento_id")
    )
    private List<Evento> eventos;
}