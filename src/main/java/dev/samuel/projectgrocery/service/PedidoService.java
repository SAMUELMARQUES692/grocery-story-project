package dev.samuel.projectgrocery.service;

import dev.samuel.projectgrocery.entity.EstoqueDeposito;
import dev.samuel.projectgrocery.entity.ItemPedido;
import dev.samuel.projectgrocery.entity.Pedido;
import dev.samuel.projectgrocery.entity.ProdutoLoja;
import dev.samuel.projectgrocery.enums.StatusPedido;
import dev.samuel.projectgrocery.enums.TipoEntrega;
import dev.samuel.projectgrocery.exception.EnderecoIncompletoException;
import dev.samuel.projectgrocery.exception.ProdutoNaoEstaAVendaException;
import dev.samuel.projectgrocery.exception.ProdutoRepetidoException;
import dev.samuel.projectgrocery.mapper.PedidoMapper;
import dev.samuel.projectgrocery.repository.EstoqueDepositoRepository;
import dev.samuel.projectgrocery.repository.PedidoRepository;
import dev.samuel.projectgrocery.repository.ProdutoLojaRepository;
import dev.samuel.projectgrocery.request.ItemPedidoRequest;
import dev.samuel.projectgrocery.request.PedidoRequest;
import dev.samuel.projectgrocery.response.PedidoResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.HashSet;
import java.util.Set;

@RequiredArgsConstructor
@Service
public class PedidoService {

    private final PedidoRepository pedidoRepository;
    private final ProdutoLojaRepository produtoLojaRepository;
    private final EstoqueDepositoRepository estoqueDepositoRepository;
    private final PedidoMapper pedidoMapper;

    @Transactional
    public PedidoResponse criar(Long clienteId, PedidoRequest request) {
        validarEndereco(request);

        Pedido pedido = Pedido.builder()
                .clienteId(clienteId)
                .tipoEntrega(request.tipoEntrega())
                .status(StatusPedido.AGUARDANDO_PAGAMENTO)
                .valorTotal(BigDecimal.ZERO)
                .build();

        if (request.tipoEntrega().equals(TipoEntrega.ENTREGA)) {
            pedido.setBairro(request.endereco().bairro());
            pedido.setCep(request.endereco().cep());
            pedido.setNumero(request.endereco().numero());
            pedido.setEstado(request.endereco().estado());
            pedido.setCidade(request.endereco().cidade());
            pedido.setRua(request.endereco().rua());
            pedido.setComplemento(request.endereco().complemento());
        }

        Set<Long> produtosVistos = new HashSet<>();

        for (ItemPedidoRequest item : request.itens()) {
            if (!produtosVistos.add(item.produtoId())) {
                throw new ProdutoRepetidoException(item.produtoId());
            }

            ProdutoLoja produtoLoja = produtoLojaRepository.findByProdutoId(item.produtoId())
                    .orElseThrow(() -> new ProdutoNaoEstaAVendaException(item.produtoId()));

            if (!produtoLoja.isVisivel() || !produtoLoja.getProduto().isAtivo()) {
                throw new ProdutoNaoEstaAVendaException(produtoLoja.getProduto().getNome());
            }

            EstoqueDeposito estoqueDeposito = estoqueDepositoRepository.findByProdutoId(item.produtoId())
                    .orElseThrow(() -> new ProdutoNaoEstaAVendaException(item.produtoId()));

            estoqueDeposito.reservar(item.quantidade());

            BigDecimal precoPedido;

            if (produtoLoja.getPrecoPromocional() != null) {
                precoPedido = produtoLoja.getPrecoPromocional();
            } else {
                precoPedido = produtoLoja.getProduto().getPrecoVenda();
            }

            ItemPedido itemPedido = ItemPedido.builder()
                    .produto(produtoLoja.getProduto())
                    .quantidade(item.quantidade())
                    .precoUnitario(precoPedido)
                    .build();

            pedido.adicionarItem(itemPedido);
            pedido.setValorTotal(pedido.getValorTotal().add(itemPedido.calcularSubtotal()));
        }

        Pedido pedidoSalvo = pedidoRepository.save(pedido);
        return pedidoMapper.toPedidoResponse(pedidoSalvo);
    }


    private void validarEndereco(PedidoRequest request) {
        if (request.tipoEntrega().equals(TipoEntrega.RETIRADA)) {
            return;
        }

        if (request.endereco() == null
                || estaVazio(request.endereco().bairro())
                || estaVazio(request.endereco().cep())
                || estaVazio(request.endereco().numero())
                || estaVazio(request.endereco().estado())
                || estaVazio(request.endereco().cidade())
                || estaVazio(request.endereco().rua())) {
            throw new EnderecoIncompletoException();
        }

    }

    private boolean estaVazio(String valor) {
        return valor == null || valor.isBlank();
    }

}
