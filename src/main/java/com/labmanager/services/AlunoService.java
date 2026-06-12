package com.labmanager.services;

import com.labmanager.model.Aluno;
import com.labmanager.repository.AlunoRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class AlunoService {

    private final AlunoRepository repo;

    public AlunoService(AlunoRepository repo) {
        this.repo = repo;
    }

    public List<Aluno> findAll() {
        return repo.findAll();
    }

    public Optional<Aluno> findById(Long id) {
        return repo.findById(id);
    }

    public Aluno save(Aluno aluno) {
        if (aluno.getCurso() == null) {
            throw new IllegalArgumentException("Curso não pode estar vazio.");
        }
        return repo.save(aluno);
    }

    public void delete(Long id) {
        repo.deleteById(id);
    }
}
