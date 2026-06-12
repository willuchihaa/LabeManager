package com.labmanager.services;

import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;
import com.labmanager.model.LancamentoFinanceiro;
import com.labmanager.repository.LancamentoFinanceiroRepository;

@Service
public class LancamentoFinanceiroService {

    private final LancamentoFinanceiroRepository repository;

    public LancamentoFinanceiroService(LancamentoFinanceiroRepository repository) {
        this.repository = repository;
    }

    public List<LancamentoFinanceiro> findAll() { return repository.findAll(); }

    public Optional<LancamentoFinanceiro> findById(Long id) { return repository.findById(id); }

    public LancamentoFinanceiro save(LancamentoFinanceiro l) { return repository.save(l); }

    public void deleteById(Long id) { repository.deleteById(id); }

}
