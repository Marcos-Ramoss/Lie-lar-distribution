package br.com.lielar.catalogo.modules.loja.repository;

import br.com.lielar.catalogo.modules.loja.entity.ConfiguracaoLoja;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ConfiguracaoLojaRepository extends JpaRepository<ConfiguracaoLoja, Short> {
}
