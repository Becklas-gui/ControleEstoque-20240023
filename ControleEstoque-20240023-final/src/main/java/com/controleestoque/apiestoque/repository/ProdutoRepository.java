package com.controleestoque.apiestoque.repository;

import com.controleestoque.apiestoque.model.Produto;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProdutoRepository extends JpaRepository<Produto, Long> {}
