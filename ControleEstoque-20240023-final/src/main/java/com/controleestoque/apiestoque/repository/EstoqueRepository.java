package com.controleestoque.apiestoque.repository;

import com.controleestoque.apiestoque.model.Estoque;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EstoqueRepository extends JpaRepository<Estoque, Long> {}
