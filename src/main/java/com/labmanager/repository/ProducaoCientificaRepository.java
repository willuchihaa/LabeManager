package com.labmanager.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.labmanager.model.ProducaoCientifica;

public interface ProducaoCientificaRepository extends JpaRepository<ProducaoCientifica, Long> {
}
