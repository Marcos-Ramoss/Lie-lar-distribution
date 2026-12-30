package br.com.lielar.catalogo.modules.loja.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.PrePersist;
import jakarta.persistence.PreUpdate;
import jakarta.persistence.Table;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.Setter;

import java.time.Instant;

@Getter
@Setter
@Entity
@Table(name = "configuracoes_loja")
public class ConfiguracaoLoja {

    public static final short ID_UNICO = 1;

    @Id
    @Column(name = "id", nullable = false)
    @Setter(AccessLevel.NONE)
    private Short id = ID_UNICO;

    @Column(name = "nome", length = 150)
    private String nome;

    @Column(name = "whatsapp", length = 15)
    private String whatsapp;

    @Column(name = "exibir_precos", nullable = false)
    private boolean exibirPrecos = false;

    @Column(name = "chave_logo", columnDefinition = "TEXT")
    private String chaveLogo;

    @Column(name = "atualizado_em", nullable = false)
    @Setter(AccessLevel.NONE)
    private Instant atualizadoEm;

    @PrePersist
    @PreUpdate
    protected void aoSalvar() {
        this.id = ID_UNICO;
        this.atualizadoEm = Instant.now();
    }
}
