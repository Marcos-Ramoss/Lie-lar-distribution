package br.com.lielar.catalogo.modules.produto.repository;

import br.com.lielar.catalogo.modules.produto.entity.Cor;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CorRepository extends JpaRepository<Cor, Long> {

    boolean existsByNomeIgnoreCase(String nome);

    List<Cor> findAllByAtivoTrueOrderByNomeAsc();
}
