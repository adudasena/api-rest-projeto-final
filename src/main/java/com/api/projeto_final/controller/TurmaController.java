package com.api.projeto_final.controller;

import com.api.projeto_final.model.Turma;
import com.api.projeto_final.repository.TurmaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/turmas")
public class TurmaController {

    @Autowired
    private TurmaRepository repository;

    @PostMapping
    public Turma criar(@RequestBody Turma turma) {
        return repository.save(turma);
    }

    @GetMapping
    public List<Turma> listar() {
        return repository.findAll();
    }

    @GetMapping("/{id}")
    public Turma buscar(@PathVariable Long id) {
        return repository.findById(id).orElse(null);
    }

    @PutMapping("/{id}")
    public Turma atualizar(@PathVariable Long id, @RequestBody Turma dados) {
        Turma turma = repository.findById(id).orElse(null);
        if (turma == null) return null;

        turma.setNome(dados.getNome());
        turma.setAno(dados.getAno());

        return repository.save(turma);
    }

    @DeleteMapping("/{id}")
    public void deletar(@PathVariable Long id) {
        repository.deleteById(id);
    }
}
