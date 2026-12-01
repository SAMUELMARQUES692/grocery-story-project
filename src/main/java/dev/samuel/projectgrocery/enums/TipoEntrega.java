package dev.samuel.projectgrocery.enums;

import lombok.Getter;

@Getter
public enum TipoEntrega {

    RETIRADA("Retirada na loja"),
    ENTREGA("Entrega em domicílio");

    private final String tipo;

    TipoEntrega(String tipo) {
        this.tipo = tipo;
    }

}
