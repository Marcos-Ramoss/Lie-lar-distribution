package br.com.lielar.catalogo.common.dto;

import java.util.List;

/**
 * Contrato padrao de paginacao da API (pagina base 0).
 */
public record PaginaResponse<T>(
        List<T> dados,
        int pagina,
        int tamanho,
        long total,
        int totalPaginas
) {
}
