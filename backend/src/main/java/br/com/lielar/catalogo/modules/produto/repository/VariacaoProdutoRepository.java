package br.com.lielar.catalogo.modules.produto.repository;

import br.com.lielar.catalogo.modules.produto.entity.VariacaoProduto;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface VariacaoProdutoRepository extends JpaRepository<VariacaoProduto, Long> {

    List<VariacaoProduto> findAllByProdutoIdOrderByIdAsc(Long produtoId);

    boolean existsBySku(String sku);

    boolean existsByProdutoIdAndAtivoTrue(Long produtoId);
}
