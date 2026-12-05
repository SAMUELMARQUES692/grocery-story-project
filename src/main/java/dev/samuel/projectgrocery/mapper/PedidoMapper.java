package dev.samuel.projectgrocery.mapper;

import dev.samuel.projectgrocery.entity.Pedido;
import dev.samuel.projectgrocery.enums.TipoEntrega;
import dev.samuel.projectgrocery.response.EnderecoResponse;
import dev.samuel.projectgrocery.response.PedidoResponse;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.ReportingPolicy;

@Mapper(componentModel = "spring", uses = ItemPedidoMapper.class,
        unmappedTargetPolicy = ReportingPolicy.ERROR)
public interface PedidoMapper {

    @Mapping(target = "tipo", source = "tipoEntrega")
    @Mapping(target = "endereco", source = "pedido")
    PedidoResponse toPedidoResponse(Pedido pedido);

    default EnderecoResponse toEnderecoResponse(Pedido pedido) {
        if (pedido.getTipoEntrega() != TipoEntrega.ENTREGA) {
            return null;
        }
        return new EnderecoResponse(
                pedido.getEstado(),
                pedido.getCidade(),
                pedido.getBairro(),
                pedido.getRua(),
                pedido.getNumero(),
                pedido.getCep(),
                pedido.getComplemento()
        );
    }

}
