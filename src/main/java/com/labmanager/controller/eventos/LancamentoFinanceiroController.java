package com.labmanager.controller.eventos;

import org.springframework.web.bind.annotation.*;
import java.util.List;
import com.labmanager.model.LancamentoFinanceiro;
import com.labmanager.services.LancamentoFinanceiroService;

@RestController
@RequestMapping("/api/financeiro")
public class LancamentoFinanceiroController {

    private final LancamentoFinanceiroService service;

    public LancamentoFinanceiroController(LancamentoFinanceiroService service) { this.service = service; }

    @GetMapping
    public List<LancamentoFinanceiro> findAll() { return service.findAll(); }

    @GetMapping("/{id}")
    public LancamentoFinanceiro findById(@PathVariable Long id) { return service.findById(id).orElse(null); }

    @PostMapping
    public LancamentoFinanceiro save(@RequestBody LancamentoFinanceiro l) { return service.save(l); }

    @PutMapping("/{id}")
    public LancamentoFinanceiro update(@PathVariable Long id, @RequestBody LancamentoFinanceiro l) {
        l.setId(id);
        return service.save(l);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) { service.deleteById(id); }
}
