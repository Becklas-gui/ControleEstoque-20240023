package com.controleestoque.apiestoque.model;

import jakarta.persistence.*;
import lombok.*;





@Entity
@Table(name = "itens_venda")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class ItemVenda {

    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(optional = false)
    @JoinColumn(name = "venda_id")
    private Venda venda;

    @ManyToOne(optional = false)
    @JoinColumn(name = "produto_id")
    private Produto produto;

    @Column(nullable = false)
    private Integer quantidade;

    @Column(nullable = false)
    private Double precoUnitario;
}
