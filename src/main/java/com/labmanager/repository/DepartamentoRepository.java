package com.labmanager.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.labmanager.model.Departamento;

public interface DepartamentoRepository extends JpaRepository<Departamento, Long> {

    boolean existsByNome(String nome);
}
