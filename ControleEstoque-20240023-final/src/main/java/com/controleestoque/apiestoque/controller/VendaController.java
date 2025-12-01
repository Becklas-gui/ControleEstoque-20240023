package com.controleestoque.apiestoque.controller;

import com.controleestoque.apiestoque.dto.VendaRequest;
import com.controleestoque.apiestoque.model.Venda;
import com.controleestoque.apiestoque.repository.VendaRepository;
import com.controleestoque.apiestoque.service.VendaService;
import jakarta.validation.Valid;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

import java.util.List;






@RestController
@RequestMapping("/api/vendas")
public class VendaController {

    private final VendaService vendaService;
    private final VendaRepository vendaRepository;

    public VendaController(VendaService vendaService, VendaRepository vendaRepository) {
        this.vendaService = vendaService;
        this.vendaRepository = vendaRepository;
    }

    @PostMapping
    public ResponseEntity<?> registrar(@Valid @RequestBody VendaRequest request) {
        Venda venda = vendaService.registrarVenda(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(venda);
    }

    @GetMapping
    public List<Venda> listar() { return vendaRepository.findAll(); }

    @GetMapping("/{id}")
    public ResponseEntity<Venda> buscar(@PathVariable Long id) {
        return vendaRepository.findById(id).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }
}
