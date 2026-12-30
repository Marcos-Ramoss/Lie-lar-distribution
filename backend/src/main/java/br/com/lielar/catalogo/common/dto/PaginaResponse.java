package br.com.lielar.catalogo.common.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

/**
 * Contrato padrao de paginacao da API (pagina base 0).
 */
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class PaginaResponse<T> {

    private List<T> dados;
    private int pagina;
    private int tamanho;
    private long total;
    private int totalPaginas;
}
