package com.labmanager.services;

import com.labmanager.model.Professor;
import com.labmanager.repository.ProfessorRepository;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class ProfessorService {

    private final ProfessorRepository repo;

    public ProfessorService(ProfessorRepository repo) {
        this.repo = repo;
    }

    public List<Professor> findAll() {
        return repo.findAll();
    }

    public Optional<Professor> findById(Long id) {
        return repo.findById(id);
    }

    public Professor save(Professor obj, boolean isAdmin) {

        if (!isAdmin)
            throw new RuntimeException("Apenas administradores podem cadastrar professores.");

        if (obj.getNome() == null || obj.getNome().isBlank())
            throw new RuntimeException("Nome é obrigatório.");

        if (obj.getEmail() == null || obj.getEmail().isBlank())
            throw new RuntimeException("Email é obrigatório.");

        return repo.save(obj);
    }

    public void deleteById(Long id, boolean isAdmin) {
        if (!isAdmin)
            throw new RuntimeException("Apenas administradores podem excluir professores.");

        repo.deleteById(id);
    }

}
