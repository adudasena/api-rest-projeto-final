package com.api.projeto_final.controller;

import com.api.projeto_final.model.Professor;
import com.api.projeto_final.repository.ProfessorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/professores")
public class ProfessorController {

    @Autowired
    private ProfessorRepository repository;

    @PostMapping
    public Professor criar(@RequestBody Professor professor) {
        return repository.save(professor);
    }

    @GetMapping
    public List<Professor> listar() {
        return repository.findAll();
    }

    @GetMapping("/{id}")
    public Professor buscar(@PathVariable Long id) {
        return repository.findById(id).orElse(null);
    }

    @PutMapping("/{id}")
    public Professor atualizar(@PathVariable Long id, @RequestBody Professor dados) {
        Professor professor = repository.findById(id).orElse(null);
        if (professor == null) return null;

        professor.setNome(dados.getNome());
        professor.setEmail(dados.getEmail());

        return repository.save(professor);
    }

    @DeleteMapping("/{id}")
    public void deletar(@PathVariable Long id) {
        repository.deleteById(id);
    }
}
