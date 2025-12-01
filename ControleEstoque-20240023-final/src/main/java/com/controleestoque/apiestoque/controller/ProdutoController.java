package com.controleestoque.apiestoque.controller;

import com.controleestoque.apiestoque.model.Produto;
import com.controleestoque.apiestoque.model.Estoque;
import com.controleestoque.apiestoque.repository.ProdutoRepository;
import jakarta.validation.Valid;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

import java.util.List;





@RestController
@RequestMapping("/api/produtos")
public class ProdutoController {

    private final ProdutoRepository repo;

    public ProdutoController(ProdutoRepository repo) {
        this.repo = repo;
    }

    @PostMapping
    public ResponseEntity<Produto> criar(@Valid @RequestBody Produto p) {
        if (p.getEstoque() != null) {
            p.getEstoque().setProduto(p);
        }
        Produto salvo = repo.save(p);
        return ResponseEntity.status(HttpStatus.CREATED).body(salvo);
    }

    @GetMapping
    public List<Produto> listar() { return repo.findAll(); }

    @GetMapping("/{id}")
    public ResponseEntity<Produto> buscar(@PathVariable Long id) {
        return repo.findById(id).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }

    @PutMapping("/{id}")
    public ResponseEntity<Produto> atualizar(@PathVariable Long id, @Valid @RequestBody Produto p) {
        return repo.findById(id).map(ex -> {
            ex.setNome(p.getNome());
            ex.setPreco(p.getPreco());
            ex.setCategoria(p.getCategoria());
            ex.setFornecedores(p.getFornecedores());
            if (p.getEstoque() != null) {
                Estoque est = ex.getEstoque();
                if (est == null) {
                    est = p.getEstoque();
                    est.setProduto(ex);
                } else {
                    est.setQuantidade(p.getEstoque().getQuantidade());
                }
                ex.setEstoque(est);
            }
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
