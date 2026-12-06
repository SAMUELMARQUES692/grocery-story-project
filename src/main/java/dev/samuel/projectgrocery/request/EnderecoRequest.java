package dev.samuel.projectgrocery.request;

import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.Builder;

@Builder
public record EnderecoRequest(
        @Size(max = 20, message = "Tamanho máximo de 20 caracteres")
        String estado,

        @Size(max = 150, message = "Tamanho máximo de 150 caracteres")
        String cidade,

        @Size(max = 150, message = "Tamanho máximo de 150 caracteres")
        String bairro,

        @Size(max = 150, message = "Tamanho máximo de 150 caracteres")
        String rua,

        @Size(max = 20, message = "Tamanho máximo de 20 caracteres")
        String numero,

        @Pattern(regexp = "\\d{8}", message = "O CEP deve ter 8 dígitos, sem hífen")
        String cep,

        @Size(max = 150, message = "Tamanho máximo de 150 caracteres")
        String complemento
) {}
