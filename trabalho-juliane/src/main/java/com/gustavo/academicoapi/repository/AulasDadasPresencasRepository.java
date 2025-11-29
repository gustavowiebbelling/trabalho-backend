package com.gustavo.academicoapi.repository;

import com.gustavo.academicoapi.domain.AulasDadasPresencas;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AulasDadasPresencasRepository extends JpaRepository<AulasDadasPresencas, Long> {
}