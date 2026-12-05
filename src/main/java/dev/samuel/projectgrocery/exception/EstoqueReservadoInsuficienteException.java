package dev.samuel.projectgrocery.exception;

public class EstoqueReservadoInsuficienteException extends RegraNegocioException {
    public EstoqueReservadoInsuficienteException(int quantidade) {
        super("ESTOQUE_RESERVADO_INSUFICIENTE", "A quantidade reservada " + quantidade + " é menor que solicitada");
    }
}
