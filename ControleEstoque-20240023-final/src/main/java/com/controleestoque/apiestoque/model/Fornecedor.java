package com.controleestoque.apiestoque.model;

import jakarta.persistence.*;
import lombok.*;
import jakarta.validation.constraints.*;

import java.util.List;





@Entity
@Table(name = "fornecedores")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class Fornecedor {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    @NotBlank(message = "nome é obrigatório")
    private String nome;

    @Column(nullable = false)
    @NotBlank(message = "cnpj é obrigatório")
    private String cnpj;

    @ManyToMany(mappedBy = "fornecedores")
    private List<Produto> produtos;
}
