package dev.samuel.projectgrocery.exception;

public class ProdutoNaoEstaAVendaException extends RegraNegocioException {
    public ProdutoNaoEstaAVendaException(String produtoName) {
        super("PRODUTO_NAO_ESTA_A_VENDA", "O produto " + produtoName + " não está à venda");
    }

    public ProdutoNaoEstaAVendaException(Long produtoId) {
        super("PRODUTO_NAO_ESTA_A_VENDA", "O produto ID " + produtoId + " não está à venda");
    }
}
