package dev.samuel.projectgrocery.exception;

public class EstoqueDisponivelInsuficienteException extends RegraNegocioException {
    public EstoqueDisponivelInsuficienteException(String produtoNome, int quantidade, int quantidadeDisponivel) {
        super("ESTOQUE_INSUFICIENTE", "Produto " + produtoNome + ": solicitado " + quantidade + ", disponível " + quantidadeDisponivel);
    }
}
