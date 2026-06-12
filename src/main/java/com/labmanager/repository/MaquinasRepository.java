package com.labmanager.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.labmanager.model.Maquina;

public interface MaquinasRepository extends JpaRepository<Maquina, Long> {
    boolean existsByTombo(String tombo);
}
