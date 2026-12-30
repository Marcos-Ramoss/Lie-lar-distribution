package br.com.lielar.catalogo.modules.auditoria.repository;

import br.com.lielar.catalogo.modules.auditoria.entity.RegistroAuditoria;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RegistroAuditoriaRepository extends JpaRepository<RegistroAuditoria, Long> {
}
