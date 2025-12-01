package com.controleestoque.apiestoque.repository;

import com.controleestoque.apiestoque.model.Categoria;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CategoriaRepository extends JpaRepository<Categoria, Long> {}
