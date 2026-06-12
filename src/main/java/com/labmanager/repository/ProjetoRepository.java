package com.labmanager.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.labmanager.model.Projeto;

public interface ProjetoRepository extends JpaRepository<Projeto, Long> {
}
