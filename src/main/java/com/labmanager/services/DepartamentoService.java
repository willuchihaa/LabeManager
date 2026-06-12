package com.labmanager.services;

import com.labmanager.model.Departamento;
import com.labmanager.repository.DepartamentoRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class DepartamentoService {

    private final DepartamentoRepository repo;

    public DepartamentoService(DepartamentoRepository repo) {
        this.repo = repo;
    }

    public List<Departamento> findAll() {
        return repo.findAll();
    }

    public Optional<Departamento> findById(Long id) {
        return repo.findById(id);
    }

    public Departamento save(Departamento departamento) {
        if (departamento.getNome() == null || departamento.getNome().isBlank()) {
            throw new IllegalArgumentException("Nome do departamento não pode ser vazio.");
        }
        return repo.save(departamento);
    }

    public void delete(Long id) {
        repo.deleteById(id);
    }
}
