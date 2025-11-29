package com.gustavo.academicoapi.dto;

import com.gustavo.academicoapi.domain.SituacaoAluno;
import lombok.Data;

@Data
public class BoletimDTO {
    private String nomeDisciplina;
    private Double nota1Bim;
    private Double nota2Bim;
    private Integer totalFaltas;
    private Double mediaFinal;
    private SituacaoAluno situacao;
    private Boolean matriculado;
}