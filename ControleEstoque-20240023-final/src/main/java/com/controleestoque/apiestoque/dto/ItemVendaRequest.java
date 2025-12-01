package com.controleestoque.apiestoque.dto;

import lombok.*;
import jakarta.validation.constraints.*;





@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class ItemVendaRequest {
    @NotNull(message = "produtoId é obrigatório")
    private Long produtoId;

    @NotNull(message = "quantidade é obrigatória")
    @Min(value = 1, message = "quantidade deve ser >= 1")
    private Integer quantidade;
}
