package br.com.lielar.catalogo.modules.banner.entity;

import br.com.lielar.catalogo.common.entity.EntidadeAuditavel;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.Setter;

import java.time.Instant;

@Getter
@Setter
@Entity
@Table(name = "banners")
public class Banner extends EntidadeAuditavel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Setter(AccessLevel.NONE)
    private Long id;

    @Column(name = "titulo", length = 120)
    private String titulo;

    @Column(name = "chave_arquivo", nullable = false, unique = true, columnDefinition = "TEXT")
    private String chaveArquivo;

    @Column(name = "texto_alternativo", length = 200)
    private String textoAlternativo;

    @Column(name = "link", columnDefinition = "TEXT")
    private String link;

    @Column(name = "ordem", nullable = false)
    private Integer ordem = 0;

    @Column(name = "inicio_em")
    private Instant inicioEm;

    @Column(name = "fim_em")
    private Instant fimEm;

    @Column(name = "ativo", nullable = false)
    private boolean ativo = true;
}
