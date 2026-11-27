package dev.samuel.projectgrocery.service;

import dev.samuel.projectgrocery.entity.ProdutoImagem;
import dev.samuel.projectgrocery.exception.CatalogoProdutoNotFoundException;
import dev.samuel.projectgrocery.repository.ProdutoImagemRepository;
import dev.samuel.projectgrocery.repository.ProdutoLojaRepository;
import dev.samuel.projectgrocery.response.CatalogoProdutoDetalheResponse;
import dev.samuel.projectgrocery.response.CatalogoProdutoResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@RequiredArgsConstructor
@Service
public class CatalogoService {

    private final ProdutoLojaRepository produtoLojaRepository;
    private final ProdutoImagemRepository produtoImagemRepository;

    @Transactional(readOnly = true)
    public Page<CatalogoProdutoResponse> listar(Long categoriaId, String busca , Pageable pageable) {
        String buscaNormalizada = busca == null ? "" : busca.trim();
        return produtoLojaRepository.buscarCatalogo(categoriaId, buscaNormalizada, pageable);
    }

    @Transactional(readOnly = true)
    public CatalogoProdutoDetalheResponse buscarCatalogoProduto(Long produtoId) {
        CatalogoProdutoResponse catalogoProdutoResponse = produtoLojaRepository.buscarProdutoCatalogo(produtoId)
                .orElseThrow(() -> new CatalogoProdutoNotFoundException(produtoId));

        List<String> imagens = produtoImagemRepository.findByProdutoLojaProdutoIdOrderByOrdem(catalogoProdutoResponse.produtoId()).stream()
                .map(ProdutoImagem::getUrl)
                .toList();

    return CatalogoProdutoDetalheResponse.builder()
            .produto(catalogoProdutoResponse)
            .imagens(imagens)
            .build();
    }



}
