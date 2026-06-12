package com.labmanager.services;

import com.labmanager.model.Objeto;
import com.labmanager.repository.ObjetoRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ObjetoService {

    private final ObjetoRepository repo;

    public ObjetoService(ObjetoRepository repo) {
        this.repo = repo;
    }

    public List<Objeto> findAll() {
        return repo.findAll();
    }

    public Optional<Objeto> findById(Long id) {
        return repo.findById(id);
    }

    // ADMIN ONLY
    public Objeto save(Objeto obj) {
        return repo.save(obj);
    }

    public void delete(Long id) {
        repo.deleteById(id);
    }
}
