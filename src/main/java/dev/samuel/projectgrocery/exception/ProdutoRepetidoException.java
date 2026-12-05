package dev.samuel.projectgrocery.exception;

public class ProdutoRepetidoException extends RegraNegocioException {
    public ProdutoRepetidoException(String produtoNome) {
        super("PRODUTO_REPETIDO", "O produto " + produtoNome + " não pode se repetir no mesmo pedido");
    }
}
