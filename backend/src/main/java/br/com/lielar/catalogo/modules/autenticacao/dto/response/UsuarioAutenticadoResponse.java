package br.com.lielar.catalogo.modules.autenticacao.dto.response;

import br.com.lielar.catalogo.modules.usuario.entity.PerfilUsuario;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class UsuarioAutenticadoResponse {

    private Long id;
    private String nome;
    private String email;
    private PerfilUsuario perfil;
}
