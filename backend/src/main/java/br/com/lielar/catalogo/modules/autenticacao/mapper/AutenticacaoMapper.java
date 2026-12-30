package br.com.lielar.catalogo.modules.autenticacao.mapper;

import br.com.lielar.catalogo.modules.autenticacao.dto.response.UsuarioAutenticadoResponse;
import br.com.lielar.catalogo.modules.usuario.entity.Usuario;
import br.com.lielar.catalogo.security.UsuarioAutenticado;
import org.mapstruct.Mapper;
import org.mapstruct.ReportingPolicy;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.ERROR)
public interface AutenticacaoMapper {

    UsuarioAutenticadoResponse paraUsuarioAutenticadoResponse(Usuario usuario);

    UsuarioAutenticadoResponse paraUsuarioAutenticadoResponse(UsuarioAutenticado usuarioAutenticado);
}
