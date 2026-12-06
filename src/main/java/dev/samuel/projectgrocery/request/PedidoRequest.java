package dev.samuel.projectgrocery.request;

import dev.samuel.projectgrocery.enums.TipoEntrega;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.Builder;

import java.util.List;

@Builder
public record PedidoRequest(

    @NotNull(message = "O campo tipo de entrega é obrigatório")
    TipoEntrega tipoEntrega,

    @Valid
    EnderecoRequest endereco,

    @Valid
    @NotEmpty(message = "O pedido deve ter pelo menos um item")
    List<ItemPedidoRequest> itens
) {}
