package dev.samuel.projectgrocery.response;

import dev.samuel.projectgrocery.enums.StatusPedido;
import dev.samuel.projectgrocery.enums.TipoEntrega;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

public record PedidoResponse(
   Long id,
   StatusPedido status,
   TipoEntrega tipo,
   BigDecimal valorTotal,
   EnderecoResponse endereco,
   List<ItemPedidoResponse> itens,
   LocalDateTime createdAt
) {}
