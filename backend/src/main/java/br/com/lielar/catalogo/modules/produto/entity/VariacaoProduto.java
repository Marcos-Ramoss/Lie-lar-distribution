package br.com.lielar.catalogo.modules.produto.entity;

import br.com.lielar.catalogo.common.entity.EntidadeAuditavel;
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

import java.math.BigDecimal;

@Getter
@Setter
@Entity
@Table(name = "variacoes_produto")
public class VariacaoProduto extends EntidadeAuditavel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Setter(AccessLevel.NONE)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "produto_id", nullable = false)
    private Produto produto;

    @Column(name = "sku", nullable = false, unique = true, length = 80)
    private String sku;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "cor_id")
    private Cor cor;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "tamanho_id")
    private Tamanho tamanho;

    @Column(name = "preco_varejo", precision = 12, scale = 2)
    private BigDecimal precoVarejo;

    @Column(name = "ativo", nullable = false)
    private boolean ativo = true;
}
