package com.labmanager.services;

import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import com.labmanager.model.Reuniao;
import com.labmanager.repository.ReuniaoRepository;

@Service
public class ReuniaoService {

    private final ReuniaoRepository repo;

    public ReuniaoService(ReuniaoRepository repo) {
        this.repo = repo;
    }

    public List<Reuniao> findAll() {
        return repo.findAll();
    }

    public Optional<Reuniao> findById(Long id) {
        return repo.findById(id);
    }

    /**
     * Regra de Negócio:
     * - Apenas ADMIN cria ou edita reuniões (esse controle é feito no Controller)
     */
    public Reuniao save(Reuniao reuniao) {
        return repo.save(reuniao);
    }

    public void delete(Long id) {
        repo.deleteById(id);
    }

    /**
     * Regra:
     * O link da ata só aparece se a reunião já ocorreu.
     */
    public Reuniao sanitizeForUser(Reuniao reuniao) {
        if (reuniao == null)
            return null;

        if (reuniao.getDataHora().isAfter(LocalDateTime.now())) {
            reuniao.setLinkAta(null);
        }

        return reuniao;
    }
}
