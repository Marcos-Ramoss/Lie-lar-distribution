package br.com.lielar.catalogo.modules.midia.repository;

import br.com.lielar.catalogo.modules.midia.entity.ImagemProduto;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ImagemProdutoRepository extends JpaRepository<ImagemProduto, Long> {

    List<ImagemProduto> findAllByProdutoIdOrderByOrdemAscIdAsc(Long produtoId);

    boolean existsByProdutoIdAndCapaTrue(Long produtoId);
}
