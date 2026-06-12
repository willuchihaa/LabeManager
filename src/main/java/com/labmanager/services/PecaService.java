package com.labmanager.services;

import com.labmanager.model.Peca;
import com.labmanager.model.Maquina;
import com.labmanager.repository.MaquinasRepository;
import com.labmanager.repository.PecaRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class PecaService {

    private final PecaRepository repo;
    private final MaquinasRepository maquinaRepo;

    public PecaService(PecaRepository repo, MaquinasRepository maquinaRepo) {
        this.repo = repo;
        this.maquinaRepo = maquinaRepo;
    }

    public List<Peca> findAll() {
        return repo.findAll();
    }

    public Optional<Peca> findById(Long id) {
        return repo.findById(id);
    }

    // ADMIN ONLY
    public Peca save(Peca peca, boolean isAdmin) {
        if (!isAdmin)
            throw new RuntimeException("Somente Admin pode cadastrar peças.");

        if (peca.getMaquina() == null || peca.getMaquina().getId() == null)
            throw new RuntimeException("Peça deve estar vinculada a uma máquina válida.");

        Maquina m = maquinaRepo.findById(peca.getMaquina().getId())
                .orElseThrow(() -> new RuntimeException("Máquina não encontrada."));

        peca.setMaquina(m);

        return repo.save(peca);
    }

    // ADMIN ONLY
    public void delete(Long id, boolean isAdmin) {
        if (!isAdmin)
            throw new RuntimeException("Somente Admin pode excluir peças.");

        repo.deleteById(id);
    }
}
