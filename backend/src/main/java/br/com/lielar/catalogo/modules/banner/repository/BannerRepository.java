package br.com.lielar.catalogo.modules.banner.repository;

import br.com.lielar.catalogo.modules.banner.entity.Banner;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface BannerRepository extends JpaRepository<Banner, Long> {

    List<Banner> findAllByAtivoTrueOrderByOrdemAscIdAsc();
}
