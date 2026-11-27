package dev.samuel.projectgrocery.exception;

public class CatalogoProdutoNotFoundException extends RecursoNaoEncontradoException {
    public CatalogoProdutoNotFoundException(Long produtoId) {
        super("CATALOGO_NAO_ENCONTRADO", "Catalogo não encontrado com o produto ID: " + produtoId);
    }
}
