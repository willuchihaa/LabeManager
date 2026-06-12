package com.labmanager.services;

import com.labmanager.model.Logistica;
import com.labmanager.repository.LogisticaRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class LogisticaService {

    private final LogisticaRepository repo;

    public LogisticaService(LogisticaRepository repo) {
        this.repo = repo;
    }

    // Todos usuários podem visualizar
    public List<Logistica> findAll() {
        return repo.findAll();
    }

    public Optional<Logistica> findById(Long id) {
        return repo.findById(id);
    }

    

    public Logistica update(Long id, Logistica logistica) {
        logistica.setId(id);
        return repo.save(logistica);
    }

    public void deleteById(Long id, boolean admin) {
       repo.deleteById(id);
    }
// Apenas Admin (validar no controller ou via Security)
    public Logistica save(Logistica logistica, boolean admin) {
        return repo.save(logistica);
    }
}
