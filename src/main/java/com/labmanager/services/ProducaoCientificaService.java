package com.labmanager.services;

import com.labmanager.model.ProducaoCientifica;
import com.labmanager.repository.ProducaoCientificaRepository;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class ProducaoCientificaService {

    private final ProducaoCientificaRepository repo;

    public ProducaoCientificaService(ProducaoCientificaRepository repo) {
        this.repo = repo;
    }

    public List<ProducaoCientifica> findAll() {
        return repo.findAll();
    }

    public Optional<ProducaoCientifica> findById(Long id) {
        return repo.findById(id);
    }

    public ProducaoCientifica save(ProducaoCientifica obj, boolean isAdmin) {

        if (!isAdmin)
            throw new RuntimeException("Apenas administradores podem registrar produção científica.");

        if (obj.getNomeArtigo() == null || obj.getNomeArtigo().isBlank())
            throw new RuntimeException("Nome do artigo é obrigatório.");

        return repo.save(obj);
    }

    public void delete(Long id, boolean isAdmin) {
        if (!isAdmin)
            throw new RuntimeException("Apenas administradores podem excluir produções científicas.");

        repo.deleteById(id);
    }
}
