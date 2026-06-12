package com.labmanager.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.labmanager.model.Pessoa;

public interface PessoaRepository extends JpaRepository<Pessoa, Long> {
    
}
