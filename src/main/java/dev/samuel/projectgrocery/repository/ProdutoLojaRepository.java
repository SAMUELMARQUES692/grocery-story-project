package dev.samuel.projectgrocery.repository;

import dev.samuel.projectgrocery.entity.ProdutoLoja;
import dev.samuel.projectgrocery.response.CatalogoProdutoResponse;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Optional;

public interface ProdutoLojaRepository extends JpaRepository<ProdutoLoja, Long> {

    Optional<ProdutoLoja> findByProdutoId(Long produtoId);

    boolean existsByProdutoId(Long produtoId);

    @Query(value = """
        SELECT new dev.samuel.projectgrocery.response.CatalogoProdutoResponse(
            p.id,
            p.nome,
            pl.descricao,
            (SELECT i.url FROM ProdutoImagem i
              WHERE i.produtoLoja = pl
                AND i.ordem = (SELECT MIN(i2.ordem) FROM ProdutoImagem i2 WHERE i2.produtoLoja = pl)),
            p.precoVenda,
            pl.precoPromocional,
            p.unidadeMedida,
            c.id,
            c.nome,
            COALESCE(e.quantidade, 0),
            pl.destaque)
        FROM ProdutoLoja pl
        JOIN pl.produto p
        JOIN p.categoria c
        LEFT JOIN EstoqueDeposito e ON e.produto = p
        WHERE pl.visivel = true
          AND p.ativo = true
          AND (:categoriaId IS NULL OR c.id = :categoriaId)
          AND LOWER(p.nome) LIKE LOWER(CONCAT('%', :busca, '%'))
        """,
            countQuery = """
        SELECT COUNT(pl)
        FROM ProdutoLoja pl
        JOIN pl.produto p
        WHERE pl.visivel = true
          AND p.ativo = true
          AND (:categoriaId IS NULL OR p.categoria.id = :categoriaId)
          AND LOWER(p.nome) LIKE LOWER(CONCAT('%', :busca, '%'))
        """)
    Page<CatalogoProdutoResponse> buscarCatalogo(@Param("categoriaId") Long categoriaId,
                                                 @Param("busca") String busca,
                                                 Pageable pageable);


    @Query(value = """
        SELECT new dev.samuel.projectgrocery.response.CatalogoProdutoResponse(
            p.id,
            p.nome,
            pl.descricao,
            (SELECT i.url FROM ProdutoImagem i
              WHERE i.produtoLoja = pl
                AND i.ordem = (SELECT MIN(i2.ordem) FROM ProdutoImagem i2 WHERE i2.produtoLoja = pl)),
            p.precoVenda,
            pl.precoPromocional,
            p.unidadeMedida,
            c.id,
            c.nome,
            COALESCE(e.quantidade, 0),
            pl.destaque)
        FROM ProdutoLoja pl
        JOIN pl.produto p
        JOIN p.categoria c
        LEFT JOIN EstoqueDeposito e ON e.produto = p
        WHERE pl.visivel = true
          AND p.ativo = true
          AND p.id = :produtoId
        """)
    Optional<CatalogoProdutoResponse> buscarProdutoCatalogo(@Param("produtoId") Long produtoId);

}
