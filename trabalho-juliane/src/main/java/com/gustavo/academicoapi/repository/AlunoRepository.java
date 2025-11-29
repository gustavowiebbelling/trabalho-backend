package com.gustavo.academicoapi.repository;

import com.gustavo.academicoapi.domain.Aluno;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AlunoRepository extends JpaRepository<Aluno, Long> {
}