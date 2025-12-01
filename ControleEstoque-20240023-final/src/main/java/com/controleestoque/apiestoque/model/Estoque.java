package com.controleestoque.apiestoque.model;

import jakarta.persistence.*;
import lombok.*;
import jakarta.validation.constraints.*;





@Entity
@Table(name = "estoques")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class Estoque {

    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotNull(message = "a quantidade é obrigatória")
    private Integer quantidade;

    @OneToOne
    @JoinColumn(name = "produto_id")
    private Produto produto;
}
