package com.controleestoque.apiestoque.repository;

import com.controleestoque.apiestoque.model.Fornecedor;
import org.springframework.data.jpa.repository.JpaRepository;

public interface FornecedorRepository extends JpaRepository<Fornecedor, Long> {}
