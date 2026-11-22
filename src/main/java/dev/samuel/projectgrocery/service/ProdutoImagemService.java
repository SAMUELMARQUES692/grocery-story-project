package dev.samuel.projectgrocery.service;

import dev.samuel.projectgrocery.entity.ProdutoImagem;
import dev.samuel.projectgrocery.entity.ProdutoLoja;
import dev.samuel.projectgrocery.exception.ProdutoImagemNotFoundException;
import dev.samuel.projectgrocery.exception.ProdutoLojaNotFoundException;
import dev.samuel.projectgrocery.mapper.ProdutoImagemMapper;
import dev.samuel.projectgrocery.repository.ProdutoImagemRepository;
import dev.samuel.projectgrocery.repository.ProdutoLojaRepository;
import dev.samuel.projectgrocery.request.ProdutoImagemRequest;
import dev.samuel.projectgrocery.response.ProdutoImagemResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@RequiredArgsConstructor
@Service
public class ProdutoImagemService {

    private final ProdutoImagemRepository produtoImagemRepository;
    private final ProdutoLojaRepository produtoLojaRepository;
    private final ProdutoImagemMapper produtoImagemMapper;

    @Transactional
    public ProdutoImagemResponse cadastrar(Long produtoId, ProdutoImagemRequest request) {
        ProdutoLoja produtoLoja = produtoLojaRepository.findByProdutoId(produtoId)
                .orElseThrow(() -> new ProdutoLojaNotFoundException(produtoId));

        Integer ordem = produtoImagemRepository.maiorOrdem(produtoLoja.getId());

        ProdutoImagem produtoImagem = produtoImagemMapper.toProdutoImagem(request);
        produtoImagem.setProdutoLoja(produtoLoja);
        produtoImagem.setOrdem(ordem + 1);
        ProdutoImagem salvar = produtoImagemRepository.save(produtoImagem);
        return produtoImagemMapper.toProdutoImagemResponse(salvar);
    }

    @Transactional(readOnly = true)
    public List<ProdutoImagemResponse> listarImagens(Long produtoId) {
        ProdutoLoja produtoLoja = produtoLojaRepository.findByProdutoId(produtoId)
                .orElseThrow(() -> new ProdutoLojaNotFoundException(produtoId));

        return produtoImagemRepository.findByProdutoLojaIdOrderByOrdem(produtoLoja.getId()).stream()
                .map(produtoImagemMapper::toProdutoImagemResponse)
                .toList();
    }

    @Transactional
    public void remover(Long produtoId, Long imagemId) {
        ProdutoLoja produtoLoja = produtoLojaRepository.findByProdutoId(produtoId)
                .orElseThrow(() -> new ProdutoLojaNotFoundException(produtoId));

        ProdutoImagem produtoImagem = produtoImagemRepository.findByIdAndProdutoLojaId(imagemId, produtoLoja.getId())
                .orElseThrow(() -> new ProdutoImagemNotFoundException(imagemId));

        produtoImagemRepository.delete(produtoImagem);
    }



}
