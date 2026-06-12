package com.labmanager.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.labmanager.model.Peca;

public interface PecaRepository extends JpaRepository <Peca, Long> {
    
}
