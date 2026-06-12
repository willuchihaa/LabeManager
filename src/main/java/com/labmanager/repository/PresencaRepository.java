package com.labmanager.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.labmanager.model.Aluno;
import com.labmanager.model.Presenca;

public interface PresencaRepository extends JpaRepository<Presenca, Long> {

    List<Presenca> findByAluno(Aluno aluno);

    List<Presenca> findByAlunoId(Long alunoId);
}
