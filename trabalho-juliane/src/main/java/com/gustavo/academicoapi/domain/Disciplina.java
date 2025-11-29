package com.gustavo.academicoapi.domain;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Data @NoArgsConstructor @AllArgsConstructor
public class Disciplina {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(unique = true) private String codigo;
    private String descricao;
    private String ementa;

    @ManyToOne
    @JoinColumn(name = "professor_id")
    private Professor professor;
}