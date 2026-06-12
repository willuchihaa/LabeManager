package com.labmanager.controller.eventos;

import org.springframework.web.bind.annotation.*;
import java.util.List;

import com.labmanager.model.Reuniao;
import com.labmanager.services.ReuniaoService;

@RestController
@RequestMapping("/api/reunioes")
public class ReuniaoController {

    private final ReuniaoService service;

    public ReuniaoController(ReuniaoService service) {
        this.service = service;
    }

    @GetMapping
    public List<Reuniao> getAll() {
        return service.findAll()
            .stream()
            .map(service::sanitizeForUser)
            .toList();
    }

    @GetMapping("/{id}")
    public Reuniao getOne(@PathVariable Long id) {
        return service.sanitizeForUser(
            service.findById(id).orElse(null)
        );
    }

    // Somente ADMIN deve acessar — controle feito via Spring Security
    @PostMapping
    public Reuniao create(@RequestBody Reuniao reuniao) {
        return service.save(reuniao);
    }

    @PutMapping("/{id}")
    public Reuniao update(@PathVariable Long id, @RequestBody Reuniao reuniao) {
        reuniao.setId(id);
        return service.save(reuniao);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }
}
