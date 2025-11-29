package com.gustavo.academicoapi.domain;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Data @NoArgsConstructor @AllArgsConstructor
public class Aluno {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String nome;
    @Column(unique = true) private String cpf;
    @Column(unique = true) private String ra;
    private Integer anoIngresso;
    private Integer periodoAtual;
}