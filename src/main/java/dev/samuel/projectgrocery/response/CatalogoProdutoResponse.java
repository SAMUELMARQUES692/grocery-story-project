package dev.samuel.projectgrocery.response;

import com.fasterxml.jackson.annotation.JsonProperty;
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

    @JsonProperty
    public BigDecimal precoFinal() {
        return precoPromocional != null ? precoPromocional : precoVenda;
    }

    @JsonProperty
    public boolean esgotado() {
        return disponivel == null || disponivel <= 0;
    }
}