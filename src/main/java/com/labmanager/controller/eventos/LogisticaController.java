package com.labmanager.controller.eventos;

import com.labmanager.model.Logistica;
import com.labmanager.services.LogisticaService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/logistica")
public class LogisticaController {

    private final LogisticaService service;

    public LogisticaController(LogisticaService service) {
        this.service = service;
    }

    @GetMapping
    public List<Logistica> listar() {
        return service.findAll();
    }

    @GetMapping("/{id}")
    public Logistica buscar(@PathVariable Long id) {
        return service.findById(id).orElse(null);
    }

    @PostMapping
    public Logistica salvar(@RequestBody Logistica logistica,
                            @RequestParam(defaultValue = "false") boolean admin) {
        return service.save(logistica, admin);
    }

    @DeleteMapping("/{id}")
    public void deletar(@PathVariable Long id,
                        @RequestParam(defaultValue = "false") boolean admin) {
        service.deleteById(id, admin);
    }
}
