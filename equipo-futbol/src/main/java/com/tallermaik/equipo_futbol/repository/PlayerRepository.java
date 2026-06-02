package com.tallermaik.equipo_futbol.repository;

import com.tallermaik.equipo_futbol.entity.PlayerEntity;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 * Acceso a la tabla "players".
 * Spring genera la implementación automáticamente.
 *
 * JpaRepository<Entidad, Tipo del id>
 *   - PlayerEntity = qué tabla
 *   - Long = tipo del campo id
 */
public interface PlayerRepository extends JpaRepository<PlayerEntity, Long> {
    // Vacío al inicio: ya heredas save(), findAll(), findById(), count(), etc.
}