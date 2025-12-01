package com.controleestoque.apiestoque.model;

import jakarta.persistence.*;
import lombok.*;
import jakarta.validation.constraints.*;





@Entity
@Table(name = "clientes")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class Cliente {

    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable=false)
    @NotBlank(message = "nome é obrigatório")
    private String nome;

    @Column(nullable=false, unique=true)
    @Email(message = "email inválido")
    @NotBlank(message = "email é obrigatório")
    private String email;
}
