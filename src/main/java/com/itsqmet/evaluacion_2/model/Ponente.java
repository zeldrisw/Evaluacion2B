package com.itsqmet.evaluacion_2.model;

import jakarta.persistence.*;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.validation.constraints.*;
import lombok.*;

import java.util.List;

@Entity
@Table(name = "ponente")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Ponente {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "El nombre es obligatorio")
    @Size(min = 3, max = 100, message = "El nombre debe tener entre 3 y 100 caracteres")
    private String nombre;

    @NotBlank(message = "La especialidad es obligatoria")
    private String especialidad;

    @NotBlank(message = "El correo es obligatorio")
    @Email(message = "Formato de correo inválido")
    private String email;

    @NotNull(message = "Los años de experiencia son obligatorios")
    @Min(value = 0, message = "Debe ser mayor o igual a 0")
    private Integer aniosExperiencia;

    @JsonIgnore
    @OneToMany(mappedBy = "ponente")
    private List<Evento> eventos;
}