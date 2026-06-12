package com.labmanager.controller.producaoCientifica;

import com.labmanager.model.ProducaoCientifica;
import com.labmanager.services.ProducaoCientificaService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/artigos")
public class ProducaoCientificaController {

    private final ProducaoCientificaService service;

    public ProducaoCientificaController(ProducaoCientificaService service) {
        this.service = service;
    }

    @GetMapping
    public List<ProducaoCientifica> listar() {
        return service.findAll();
    }

    @GetMapping("/{id}")
    public ProducaoCientifica buscar(@PathVariable Long id) {
        return service.findById(id).orElse(null);
    }

    @PostMapping
    public ProducaoCientifica salvar(@RequestBody ProducaoCientifica artigo,
                                     @RequestParam(defaultValue = "false") boolean admin) {
        return service.save(artigo, admin);
    }

    @DeleteMapping("/{id}")
    public void deletar(@PathVariable Long id,
                        @RequestParam(defaultValue = "false") boolean admin) {
        service.delete(id, admin);
    }
}
