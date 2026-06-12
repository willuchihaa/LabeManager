package com.labmanager.services;

import com.labmanager.model.Parceiro;
import com.labmanager.repository.ParceiroRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ParceiroService {

    private final ParceiroRepository repo;

    public ParceiroService(ParceiroRepository repo) {
        this.repo = repo;
    }

    public List<Parceiro> findAll() {
        return repo.findAll();
    }

    public Optional<Parceiro> findById(Long id) {
        return repo.findById(id);
    }

    // ADMIN ONLY
    public Parceiro save(Parceiro parceiro) {
        return repo.save(parceiro);
    }

    public void delete(Long id) {
        repo.deleteById(id);
    }
}
