package com.labmanager.services;

import com.labmanager.model.Maquina;
import com.labmanager.repository.MaquinasRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class MaquinaService {

    private final MaquinasRepository repo;

    public MaquinaService(MaquinasRepository repo) {
        this.repo = repo;
    }

    // VISUALIZAÇÃO (todos usuários autenticados)
    public List<Maquina> findAll() {
        return repo.findAll();
    }

    public Optional<Maquina> findById(Long id) {
        return repo.findById(id);
    }

    // ADMIN ONLY
    public Maquina save(Maquina maquina) {

        // REGRA: Tombo deve ser único
        if (maquina.getId() == null && repo.existsByTombo(maquina.getTombo())) {
            throw new RuntimeException("Tombo já cadastrado.");
        }

        // REGRA: manter consistência bidirecional das peças
        if (maquina.getPecas() != null) {
            maquina.getPecas().forEach(p -> p.setMaquina(maquina));
        }

        return repo.save(maquina);
    }

    public void delete(Long id) {
        repo.deleteById(id);
    }
}
