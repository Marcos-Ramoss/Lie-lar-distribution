package br.com.lielar.catalogo.modules.midia.entity;

import br.com.lielar.catalogo.common.entity.EntidadeAuditavel;
import br.com.lielar.catalogo.modules.produto.entity.Produto;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "imagens_produto")
public class ImagemProduto extends EntidadeAuditavel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Setter(AccessLevel.NONE)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "produto_id", nullable = false)
    private Produto produto;

    @Column(name = "chave_arquivo", nullable = false, unique = true, columnDefinition = "TEXT")
    private String chaveArquivo;

    @Column(name = "texto_alternativo", length = 200)
    private String textoAlternativo;

    @Column(name = "ordem", nullable = false)
    private Integer ordem = 0;

    @Column(name = "capa", nullable = false)
    private boolean capa = false;
}
