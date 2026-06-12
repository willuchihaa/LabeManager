package com.labmanager.services;

import com.labmanager.model.Pessoa;
import com.labmanager.repository.PessoaRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class PessoaService {

    private final PessoaRepository repo;

    public PessoaService(PessoaRepository repo) {
        this.repo = repo;
    }

    public List<Pessoa> findAll() {
        return repo.findAll();
    }

    public Optional<Pessoa> findById(Long id) {
        return repo.findById(id);
    }

    public Pessoa update(Long id, Pessoa novaPessoa, Long requesterId, boolean isAdmin) {
        Pessoa atual = repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Pessoa não encontrada"));

        if (!isAdmin && !atual.getId().equals(requesterId))
            throw new RuntimeException("Usuário comum só pode editar o próprio perfil.");

        atual.setNome(novaPessoa.getNome());
        atual.setEmail(novaPessoa.getEmail());

        return repo.save(atual);
    }

    public void delete(Long id, boolean isAdmin) {
        if (!isAdmin)
            throw new RuntimeException("Somente Admin pode excluir pessoas.");

        repo.deleteById(id);
    }
}
