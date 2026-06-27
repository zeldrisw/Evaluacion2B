package com.itsqmet.evaluacion_2.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.Size;
import lombok.*;

@Entity
@Table(name = "perfil_ponente")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class PerfilPonente {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Size(max = 500, message = "La biografía debe tener máximo 500 caracteres")
    private String biografia;

    @Size(max = 255, message = "El enlace de LinkedIn debe tener máximo 255 caracteres")
    private String linkedin;

    @Size(max = 255, message = "La página web debe tener máximo 255 caracteres")
    private String paginaWeb;

    @OneToOne
    @JoinColumn(name = "ponente_id")
    private Ponente ponente;
}