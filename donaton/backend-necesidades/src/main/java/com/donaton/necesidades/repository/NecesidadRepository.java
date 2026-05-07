package com.donaton.necesidades.repository;

import com.donaton.necesidades.modelo.Necesidad;
import org.springframework.data.jpa.repository.JpaRepository;

public interface NecesidadRepository extends JpaRepository<Necesidad, Long> {
}