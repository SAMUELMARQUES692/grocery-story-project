package dev.samuel.projectgrocery.controller;

import dev.samuel.projectgrocery.request.ProdutoImagemRequest;
import dev.samuel.projectgrocery.response.ProdutoImagemResponse;
import dev.samuel.projectgrocery.service.ProdutoImagemService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RequiredArgsConstructor
@RequestMapping("/api/admin/produtos/{produtoId}/loja/imagens")
@RestController
public class ProdutoImagemController {

    private final ProdutoImagemService produtoImagemService;

    @PostMapping
    public ResponseEntity<ProdutoImagemResponse> cadastrar(@PathVariable Long produtoId, @RequestBody @Valid ProdutoImagemRequest request) {
        ProdutoImagemResponse response = produtoImagemService.cadastrar(produtoId, request);
        URI location = URI.create("/api/admin/produtos/" + produtoId + "/loja/imagens/" + response.id());
        return ResponseEntity.created(location).body(response);
    }

    @GetMapping
    public ResponseEntity<List<ProdutoImagemResponse>> listarImagens(@PathVariable Long produtoId) {
        return ResponseEntity.ok(produtoImagemService.listarImagens(produtoId));
    }

    @DeleteMapping("/{imagemId}")
    public ResponseEntity<Void> remover(@PathVariable Long produtoId, @PathVariable Long imagemId) {
        produtoImagemService.remover(produtoId, imagemId);
        return ResponseEntity.noContent().build();
    }




}
