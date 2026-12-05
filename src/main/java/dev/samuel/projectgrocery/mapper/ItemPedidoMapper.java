package dev.samuel.projectgrocery.mapper;

import dev.samuel.projectgrocery.entity.ItemPedido;
import dev.samuel.projectgrocery.response.ItemPedidoResponse;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.ReportingPolicy;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.ERROR)
public interface ItemPedidoMapper {

    @Mapping(target = "produtoId", source = "produto.id")
    @Mapping(target = "produtoNome", source = "produto.nome")
    @Mapping(target = "subTotal", expression = "java(pedido.calcularSubtotal())")
    ItemPedidoResponse toItemPedidoResponse(ItemPedido pedido);

}
