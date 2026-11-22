package dev.samuel.projectgrocery.response;

import java.math.BigDecimal;

public record CatalogoProdutoResponse(
      String nome,
      BigDecimal preco,
      String descricao,
      String precoPromocional,
      String capa,
      Integer saldo,
      String categoria
) {}
