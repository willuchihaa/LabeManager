package com.labmanager.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.labmanager.model.Professor;

public interface ProfessorRepository extends JpaRepository<Professor, Long> {

    
}
