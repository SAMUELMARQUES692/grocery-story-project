package dev.samuel.projectgrocery.controller;

import dev.samuel.projectgrocery.response.CatalogoProdutoDetalheResponse;
import dev.samuel.projectgrocery.response.CatalogoProdutoResponse;
import dev.samuel.projectgrocery.service.CatalogoService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RequiredArgsConstructor
@RestController
@RequestMapping("/api/loja/produtos")
public class CatalogoController {

    private final CatalogoService catalogoService;

    @GetMapping
    public ResponseEntity<Page<CatalogoProdutoResponse>> listar(@RequestParam(required = false) Long categoriaId,
                                                                @RequestParam(required = false) String busca,
                                                                @PageableDefault(size = 20, sort = "produto.nome") Pageable pageable) {
        return ResponseEntity.ok(catalogoService.listar(categoriaId, busca, pageable));
    }

    @GetMapping("/{produtoId}")
    public ResponseEntity<CatalogoProdutoDetalheResponse> buscarCatalogoProduto(@PathVariable Long produtoId) {
        return ResponseEntity.ok(catalogoService.buscarCatalogoProduto(produtoId));
    }

}
