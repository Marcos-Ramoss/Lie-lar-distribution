package br.com.lielar.catalogo.modules.produto.repository;

import br.com.lielar.catalogo.modules.produto.entity.Produto;
import br.com.lielar.catalogo.modules.produto.entity.StatusProduto;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface ProdutoRepository extends JpaRepository<Produto, Long> {

    Optional<Produto> findBySlugAndStatus(String slug, StatusProduto status);

    boolean existsBySlug(String slug);

    boolean existsByReferencia(String referencia);
}
