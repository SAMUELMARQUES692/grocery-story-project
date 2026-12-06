package dev.samuel.projectgrocery.exception;

public class ProdutoRepetidoException extends RegraNegocioException {
    public ProdutoRepetidoException(Long produtoId) {
        super("PRODUTO_REPETIDO", "O produto com o ID " + produtoId + " não pode se repetir no mesmo pedido");
    }
}
