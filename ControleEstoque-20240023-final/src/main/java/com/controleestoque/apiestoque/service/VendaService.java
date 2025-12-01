package com.controleestoque.apiestoque.service;

import com.controleestoque.apiestoque.dto.*;
import com.controleestoque.apiestoque.exception.InsufficientStockException;
import com.controleestoque.apiestoque.model.*;
import com.controleestoque.apiestoque.repository.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;
import java.util.stream.Collectors;





@Service
public class VendaService {

    private final VendaRepository vendaRepository;
    private final ProdutoRepository produtoRepository;
    private final ClienteRepository clienteRepository;

    public VendaService(VendaRepository vendaRepository,
                        ProdutoRepository produtoRepository,
                        ClienteRepository clienteRepository) {
        this.vendaRepository = vendaRepository;
        this.produtoRepository = produtoRepository;
        this.clienteRepository = clienteRepository;
    }

    @Transactional
    public Venda registrarVenda(VendaRequest request) {

        Cliente cliente = clienteRepository.findById(request.getClienteId())
                .orElseThrow(() -> new IllegalArgumentException("Cliente não encontrado: " + request.getClienteId()));

        Set<Long> ids = request.getItens().stream().map(ItemVendaRequest::getProdutoId).collect(Collectors.toSet());
        List<Produto> produtos = produtoRepository.findAllById(ids);
        Map<Long, Produto> mapa = produtos.stream().collect(Collectors.toMap(Produto::getId, p -> p));

        for (ItemVendaRequest item : request.getItens()) {
            Produto p = mapa.get(item.getProdutoId());
            if (p == null) throw new IllegalArgumentException("Produto não encontrado: " + item.getProdutoId());
            if (item.getQuantidade() <= 0) throw new IllegalArgumentException("Quantidade inválida para produto: " + p.getId());
            int disponivel = p.getEstoque().getQuantidade();
            if (item.getQuantidade() > disponivel) {
                throw new InsufficientStockException(String.format("Produto '%s' (id=%d) - estoque insuficiente. Solicitado=%d, Disponível=%d",
                        p.getNome(), p.getId(), item.getQuantidade(), disponivel));
            }
        }

        Venda venda = new Venda();
        venda.setCliente(cliente);
        venda.setItens(new ArrayList<>());
        double total = 0.0;

        for (ItemVendaRequest item : request.getItens()) {
            Produto p = mapa.get(item.getProdutoId());
            int qtd = item.getQuantidade();
            double preco = p.getPreco();
            Estoque e = p.getEstoque();
            e.setQuantidade(e.getQuantidade() - qtd);
            produtoRepository.save(p);

            ItemVenda iv = ItemVenda.builder()
                    .venda(venda)
                    .produto(p)
                    .quantidade(qtd)
                    .precoUnitario(preco)
                    .build();
            venda.getItens().add(iv);
            total += preco * qtd;
        }
        venda.setValorTotal(total);
        return vendaRepository.save(venda);
    }
}
