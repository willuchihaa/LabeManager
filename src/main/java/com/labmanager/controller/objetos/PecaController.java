package com.labmanager.controller.objetos;

import com.labmanager.model.Peca;
import com.labmanager.services.PecaService;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/pecas")
public class PecaController {

    private final PecaService service;

    public PecaController(PecaService service) {
        this.service = service;
    }

    @GetMapping
    public List<Peca> findAll() {
        return service.findAll();
    }

    @GetMapping("/{id}")
    public Peca findById(@PathVariable Long id) {
        return service.findById(id).orElse(null);
    }

    @PostMapping
    public Peca create(@RequestBody Peca peca) {
        return service.save(peca, false);
    }

    @PutMapping("/{id}")
    public Peca update(@PathVariable Long id, @RequestBody Peca peca) {
        peca.setId(id);
        return service.save(peca,false);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        service.delete(id, false);
    }
}
