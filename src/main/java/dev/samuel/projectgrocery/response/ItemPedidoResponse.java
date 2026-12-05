package dev.samuel.projectgrocery.response;

import java.math.BigDecimal;

public record ItemPedidoResponse(
    Long produtoId,
    String produtoNome,
    Integer quantidade,
    BigDecimal precoUnitario,
    BigDecimal subTotal
) {}
