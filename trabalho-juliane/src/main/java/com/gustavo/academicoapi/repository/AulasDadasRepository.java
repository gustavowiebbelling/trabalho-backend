package com.gustavo.academicoapi.repository;

import com.gustavo.academicoapi.domain.AulasDadas;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AulasDadasRepository extends JpaRepository<AulasDadas, Long> {
}