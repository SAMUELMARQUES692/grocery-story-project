package dev.samuel.projectgrocery.enums;

import lombok.Getter;

@Getter
public enum StatusPedido {

    AGUARDANDO_PAGAMENTO("Aguardando pagamento"),
    PAGO("Pago"),
    EM_SEPARACAO("Em separação"),
    PRONTO("Pronto"),
    ENTREGUE("Entregue"),
    CANCELADO("Cancelado"),
    EXPIRADO("Expirado");

    private final String status;

    StatusPedido(String status) {
        this.status = status;
    }
}
