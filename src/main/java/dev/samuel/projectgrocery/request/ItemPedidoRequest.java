package dev.samuel.projectgrocery.request;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

public record ItemPedidoRequest(

        @NotNull(message = "O campo produto é obrigatório")
        Long produtoId,

        @NotNull(message = "O campo quantidade é obrigatório")
        @Min(value = 1, message = "A quantidade mínima é 1")
        @Max(value = 50, message = "A quantidade máxima por produto é 50")
        Integer quantidade
){}
