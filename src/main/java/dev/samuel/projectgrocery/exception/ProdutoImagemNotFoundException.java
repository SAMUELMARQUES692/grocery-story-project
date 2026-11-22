package dev.samuel.projectgrocery.exception;

public class ProdutoImagemNotFoundException extends RecursoNaoEncontradoException {
    public ProdutoImagemNotFoundException(Long produtoId) {
        super("IMAGEM_NAO_ENCONTRADA", "Não foi encotrado a imagem com o ID: " + produtoId);
    }
}
