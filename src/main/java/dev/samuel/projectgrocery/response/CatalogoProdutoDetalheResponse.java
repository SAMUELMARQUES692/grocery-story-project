package dev.samuel.projectgrocery.response;

import lombok.Builder;

import java.util.List;

@Builder
public record CatalogoProdutoDetalheResponse(

        CatalogoProdutoResponse produto,
        List<String> imagens
) {}
