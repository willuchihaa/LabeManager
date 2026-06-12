package com.labmanager.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.labmanager.model.Objeto;

public interface ObjetoRepository extends JpaRepository<Objeto, Long> {
}
