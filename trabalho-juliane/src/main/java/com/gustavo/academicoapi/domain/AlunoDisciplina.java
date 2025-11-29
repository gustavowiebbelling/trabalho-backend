package com.gustavo.academicoapi.domain;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Data @NoArgsConstructor @AllArgsConstructor
public class AlunoDisciplina {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "aluno_id")
    private Aluno aluno;

    @ManyToOne
    @JoinColumn(name = "disciplina_id")
    private Disciplina disciplina;

    private Double nota1Bim;
    private Double nota2Bim;
    private Integer faltas1Bim = 0;
    private Integer faltas2Bim = 0;

    private Boolean matriculado = true;

    @Enumerated(EnumType.STRING)
    private SituacaoAluno situacao = SituacaoAluno.EM_CURSO;
}