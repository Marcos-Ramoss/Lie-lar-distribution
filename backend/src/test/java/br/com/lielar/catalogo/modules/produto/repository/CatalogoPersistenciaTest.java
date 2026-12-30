package br.com.lielar.catalogo.modules.produto.repository;

import br.com.lielar.catalogo.modules.categoria.entity.Categoria;
import br.com.lielar.catalogo.modules.categoria.repository.CategoriaRepository;
import br.com.lielar.catalogo.modules.produto.entity.Cor;
import br.com.lielar.catalogo.modules.produto.entity.Produto;
import br.com.lielar.catalogo.modules.produto.entity.StatusProduto;
import br.com.lielar.catalogo.modules.produto.entity.Tamanho;
import br.com.lielar.catalogo.modules.produto.entity.VariacaoProduto;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.test.context.ActiveProfiles;

import java.math.BigDecimal;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
@ActiveProfiles("test")
class CatalogoPersistenciaTest {

    @Autowired
    private CategoriaRepository categoriaRepository;

    @Autowired
    private ProdutoRepository produtoRepository;

    @Autowired
    private CorRepository corRepository;

    @Autowired
    private TamanhoRepository tamanhoRepository;

    @Autowired
    private VariacaoProdutoRepository variacaoRepository;

    @Test
    void devePersistirProdutoComCategoriaEVariacao() {
        Categoria categoria = new Categoria();
        categoria.setNome("Feminino");
        categoria.setSlug("feminino");
        categoria = categoriaRepository.save(categoria);

        Cor cor = new Cor();
        cor.setNome("Preto");
        cor.setCodigoHex("#111111");
        cor = corRepository.save(cor);

        Tamanho tamanho = new Tamanho();
        tamanho.setNome("M");
        tamanho.setOrdem(2);
        tamanho = tamanhoRepository.save(tamanho);

        Produto produto = new Produto();
        produto.setNome("Camiseta Basica");
        produto.setReferencia("CAM001");
        produto.setSlug("camiseta-basica");
        produto.setCategoria(categoria);
        produto.setStatus(StatusProduto.PUBLICADO);
        produto = produtoRepository.save(produto);

        VariacaoProduto variacao = new VariacaoProduto();
        variacao.setProduto(produto);
        variacao.setSku("CAM001-PT-M");
        variacao.setCor(cor);
        variacao.setTamanho(tamanho);
        variacao.setPrecoVarejo(new BigDecimal("49.90"));
        variacao = variacaoRepository.save(variacao);

        assertThat(produto.getId()).isNotNull();
        assertThat(produto.getCriadoEm()).isNotNull();
        assertThat(produto.getAtualizadoEm()).isNotNull();
        assertThat(variacao.getPrecoVarejo()).isEqualByComparingTo("49.90");
        assertThat(produtoRepository.findBySlugAndStatus("camiseta-basica", StatusProduto.PUBLICADO)).isPresent();
    }
}
