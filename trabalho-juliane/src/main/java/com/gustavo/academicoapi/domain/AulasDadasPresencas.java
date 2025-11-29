package com.gustavo.academicoapi.domain;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Data @NoArgsConstructor @AllArgsConstructor
public class AulasDadasPresencas {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private Boolean falta;

    @ManyToOne
    @JoinColumn(name = "aula_dada_id")
    private AulasDadas aulaDada;

    @ManyToOne
    @JoinColumn(name = "aluno_id")
    private Aluno aluno;
}