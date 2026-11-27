package dev.samuel.projectgrocery.response;

import dev.samuel.projectgrocery.enums.UnidadeMedida;

import java.math.BigDecimal;

public record CatalogoProdutoResponse(
        Long produtoId,
        String nome,
        String descricao,
        String imagemCapa,
        BigDecimal precoVenda,
        BigDecimal precoPromocional,
        UnidadeMedida unidadeMedida,
        Long categoriaId,
        String categoriaNome,
        Integer disponivel,
        boolean destaque
) {
    public BigDecimal precoFinal() {
        return precoPromocional != null ? precoPromocional : precoVenda;
    }

    public boolean esgotado() {
        return disponivel == null || disponivel <= 0;
    }
}