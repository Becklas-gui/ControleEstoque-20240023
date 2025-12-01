package com.controleestoque.apiestoque.dto;

import lombok.*;
import jakarta.validation.constraints.*;
import java.util.List;
 




@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class VendaRequest {
    @NotNull(message = "clienteId é obrigatório")
    private Long clienteId;

    @NotNull(message = "itens é obrigatório")
    @Size(min = 1, message = "deve ter pelo menos um item")
    private List<ItemVendaRequest> itens;
}
