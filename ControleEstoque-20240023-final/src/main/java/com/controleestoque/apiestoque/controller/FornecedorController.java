package com.controleestoque.apiestoque.controller;

import com.controleestoque.apiestoque.model.Fornecedor;
import com.controleestoque.apiestoque.repository.FornecedorRepository;
import jakarta.validation.Valid;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

import java.util.List;





@RestController
@RequestMapping("/api/fornecedores")
public class FornecedorController {

    private final FornecedorRepository repo;

    public FornecedorController(FornecedorRepository repo) {
        this.repo = repo;
    }

    @PostMapping
    public ResponseEntity<Fornecedor> criar(@Valid @RequestBody Fornecedor f) {
        return ResponseEntity.status(HttpStatus.CREATED).body(repo.save(f));
    }

    @GetMapping
    public List<Fornecedor> listar() { return repo.findAll(); }

    @GetMapping("/{id}")
    public ResponseEntity<Fornecedor> buscar(@PathVariable Long id) {
        return repo.findById(id).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }

    @PutMapping("/{id}")
    public ResponseEntity<Fornecedor> atualizar(@PathVariable Long id, @Valid @RequestBody Fornecedor f) {
        return repo.findById(id).map(ex -> {
            ex.setNome(f.getNome());
            ex.setCnpj(f.getCnpj());
            return ResponseEntity.ok(repo.save(ex));
        }).orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deletar(@PathVariable Long id) {
        if (!repo.existsById(id)) return ResponseEntity.notFound().build();
        repo.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
