package com.labmanager.services;

import com.labmanager.model.Edital;
import com.labmanager.repository.EditalRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Service
public class EditalService {

    private final EditalRepository repo;

    public EditalService(EditalRepository repo) {
        this.repo = repo;
    }

    public List<Edital> findAll() {
        return repo.findAll();
    }

    public Optional<Edital> findById(Long id) {
        return repo.findById(id);
    }

    public Edital save(Edital edital) {

        if (!edital.getStatus().equalsIgnoreCase("ABERTO") &&
            !edital.getStatus().equalsIgnoreCase("FECHADO")) {
            throw new IllegalArgumentException("Status inválido. Use ABERTO ou FECHADO.");
        }

        if (edital.getPrazo() != null && edital.getPrazo().isBefore(LocalDate.now())) {
            throw new IllegalArgumentException("Prazo não pode ser anterior à data atual.");
        }

        return repo.save(edital);
    }

    public void delete(Long id) {
        repo.deleteById(id);
    }
}
