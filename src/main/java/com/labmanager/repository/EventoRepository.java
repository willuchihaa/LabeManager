package com.labmanager.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.labmanager.model.Evento;

public interface EventoRepository extends JpaRepository<Evento, Long> {
}
