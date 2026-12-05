package dev.samuel.projectgrocery.exception;

public class EnderecoIncompletoException extends RegraNegocioException {
    public EnderecoIncompletoException() {
        super("ENDERECO_INCOMPLETO", "O endereço não foi preenchido ou está incompleto");
    }
}
