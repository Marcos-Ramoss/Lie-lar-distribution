package br.com.lielar.catalogo.modules.produto.repository;

import br.com.lielar.catalogo.modules.produto.entity.Tamanho;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface TamanhoRepository extends JpaRepository<Tamanho, Long> {

    boolean existsByNomeIgnoreCase(String nome);

    List<Tamanho> findAllByAtivoTrueOrderByOrdemAscNomeAsc();
}
