package com.labmanager.services;

import com.labmanager.model.Projeto;
import com.labmanager.repository.ProjetoRepository;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class ProjetoService {

    private final ProjetoRepository repo;

    public ProjetoService(ProjetoRepository repo) {
        this.repo = repo;
    }

    public List<Projeto> findAll(boolean isAdmin) {

        List<Projeto> lista = repo.findAll();

        if (!isAdmin) {
            lista.forEach(p -> p.setRepoLink(null));
        }

        return lista;
    }

    public Optional<Projeto> findById(Long id, boolean isAdmin) {

        Optional<Projeto> p = repo.findById(id);

        if (p.isPresent() && !isAdmin) {
            p.get().setRepoLink(null);
        }

        return p;
    }

    public Projeto save(Projeto obj, boolean isAdmin) {

        if (!isAdmin)
            throw new RuntimeException("Apenas administradores podem criar ou editar projetos.");

        if (obj.getNome() == null || obj.getNome().isBlank())
            throw new RuntimeException("Nome do projeto é obrigatório.");

        if (obj.getStatus() == null || obj.getStatus().isBlank())
            throw new RuntimeException("Status do projeto é obrigatório.");

        return repo.save(obj);
    }

    public void delete(Long id, boolean isAdmin) {

        if (!isAdmin)
            throw new RuntimeException("Apenas administradores podem excluir um projeto.");

        repo.deleteById(id);
    }
}
