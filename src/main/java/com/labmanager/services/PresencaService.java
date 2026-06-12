package com.labmanager.services;

import com.labmanager.model.Presenca;
import com.labmanager.model.Aluno;
import com.labmanager.repository.PresencaRepository;
import com.labmanager.repository.AlunoRepository;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PresencaService {

    private final PresencaRepository repo;
    private final AlunoRepository alunoRepo;

    public PresencaService(PresencaRepository repo, AlunoRepository alunoRepo) {
        this.repo = repo;
        this.alunoRepo = alunoRepo;
    }

    // ===============================
    // ADMIN: Registrar presença
    // ===============================
    public Presenca registrarPresenca(Long alunoId, Presenca p, boolean isAdmin) {

        if (!isAdmin)
            throw new SecurityException("Somente Admin pode registrar presença.");

        Aluno aluno = alunoRepo.findById(alunoId)
                .orElseThrow(() -> new IllegalArgumentException("Aluno não encontrado."));

        p.setAluno(aluno);
        return repo.save(p);
    }

    // ===============================
    // ADMIN: Editar presença existente
    // ===============================
    public Presenca editarPresenca(Long presencaId, Presenca novaPresenca, boolean isAdmin) {

        if (!isAdmin)
            throw new SecurityException("Somente Admin pode editar presença.");

        Presenca existente = repo.findById(presencaId)
                .orElseThrow(() -> new IllegalArgumentException("Presença não encontrada."));

        existente.setData(novaPresenca.getData());
        existente.setPresente(novaPresenca.isPresente());
        existente.setJustificativa(novaPresenca.getJustificativa());

        return repo.save(existente);
    }

    // ===============================
    // ADMIN: Ver todas as presenças
    // ===============================
    public List<Presenca> findAll(boolean isAdmin) {

        if (!isAdmin)
            throw new SecurityException("Acesso negado.");

        return repo.findAll();
    }

    // ===============================
    // USER → vê apenas a própria presença
    // ADMIN → vê qualquer uma
    // ===============================
    public List<Presenca> findByAluno(Long alunoId, Long requesterId, boolean isAdmin) {

        if (!isAdmin && !alunoId.equals(requesterId))
            throw new SecurityException("Usuário só pode ver o próprio histórico.");

        return repo.findByAlunoId(alunoId);
    }

    // ===============================
    // ADMIN: excluir presença
    // ===============================
    public void delete(Long presencaId, boolean isAdmin) {

        if (!isAdmin)
            throw new SecurityException("Somente Admin pode remover presenças.");

        if (!repo.existsById(presencaId))
            throw new IllegalArgumentException("Presença não existe.");

        repo.deleteById(presencaId);
    }

    // ===============================
    // Método compatível com controllers genéricos (opcional)
    // ===============================
    public Presenca save(Presenca presenca) {
        // Não permitido para usuários comuns
        throw new UnsupportedOperationException(
                "Use registrarPresenca() (Admin Only). Usuários comuns não têm permissão para salvar presença."
        );
    }
}
