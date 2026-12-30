package br.com.lielar.catalogo.modules.auditoria.usecase;

import br.com.lielar.catalogo.modules.auditoria.entity.RegistroAuditoria;
import br.com.lielar.catalogo.modules.auditoria.repository.RegistroAuditoriaRepository;
import br.com.lielar.catalogo.modules.usuario.entity.Usuario;
import br.com.lielar.catalogo.modules.usuario.repository.UsuarioRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class RegistrarAuditoriaUseCase {

    private final RegistroAuditoriaRepository auditoriaRepository;
    private final UsuarioRepository usuarioRepository;

    public RegistrarAuditoriaUseCase(
            RegistroAuditoriaRepository auditoriaRepository,
            UsuarioRepository usuarioRepository
    ) {
        this.auditoriaRepository = auditoriaRepository;
        this.usuarioRepository = usuarioRepository;
    }

    @Transactional
    public void executar(Long usuarioId, String acao, String recurso, Long recursoId, String resumo) {
        RegistroAuditoria registro = new RegistroAuditoria();
        if (usuarioId != null) {
            Usuario usuario = usuarioRepository.getReferenceById(usuarioId);
            registro.setUsuario(usuario);
        }
        registro.setAcao(acao);
        registro.setRecurso(recurso);
        registro.setRecursoId(recursoId);
        registro.setResumo(resumo);
        auditoriaRepository.save(registro);
    }
}
