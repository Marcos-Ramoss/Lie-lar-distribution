package br.com.lielar.catalogo.modules.marca.repository;

import br.com.lielar.catalogo.modules.marca.entity.Marca;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface MarcaRepository extends JpaRepository<Marca, Long> {

    Optional<Marca> findBySlug(String slug);

    boolean existsBySlug(String slug);

    List<Marca> findAllByAtivoTrueOrderByNomeAsc();
}
