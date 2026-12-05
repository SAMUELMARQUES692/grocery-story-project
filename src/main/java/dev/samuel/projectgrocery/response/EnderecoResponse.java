package dev.samuel.projectgrocery.response;

public record EnderecoResponse(
        String estado,
        String cidade,
        String bairro,
        String rua,
        String numero,
        String cep,
        String complemento
) {}
