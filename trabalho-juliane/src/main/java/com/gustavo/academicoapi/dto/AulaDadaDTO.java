package com.gustavo.academicoapi.dto;

import lombok.Data;

import java.time.LocalDate;

@Data
public class AulaDadaDTO {
    private LocalDate data;
    private String observacoes;
}