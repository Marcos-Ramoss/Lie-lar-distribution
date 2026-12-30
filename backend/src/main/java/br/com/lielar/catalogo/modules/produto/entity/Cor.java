package br.com.lielar.catalogo.modules.produto.entity;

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
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

@Getter
@Setter
@Entity
@Table(name = "cores")
public class Cor extends EntidadeAuditavel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Setter(AccessLevel.NONE)
    private Long id;

    @Column(name = "nome", nullable = false, length = 50)
    private String nome;

    @JdbcTypeCode(SqlTypes.CHAR)
    @Column(name = "codigo_hex", length = 7, columnDefinition = "CHAR(7)")
    private String codigoHex;

    @Column(name = "ativo", nullable = false)
    private boolean ativo = true;
}
