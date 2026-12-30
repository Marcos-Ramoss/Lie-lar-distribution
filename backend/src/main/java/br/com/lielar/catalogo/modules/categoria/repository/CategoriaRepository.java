package br.com.lielar.catalogo.modules.categoria.repository;

import br.com.lielar.catalogo.modules.categoria.entity.Categoria;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface CategoriaRepository extends JpaRepository<Categoria, Long> {

    Optional<Categoria> findBySlug(String slug);

    boolean existsBySlug(String slug);

    List<Categoria> findAllByAtivoTrueOrderByOrdemAscNomeAsc();
}
