package com.gustavo.academicoapi.repository;

import com.gustavo.academicoapi.domain.Professor;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProfessorRepository extends JpaRepository<Professor, Long> {
}