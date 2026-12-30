package br.com.lielar.catalogo.security;

import br.com.lielar.catalogo.modules.usuario.entity.PerfilUsuario;

public record UsuarioAutenticado(
        Long id,
        String nome,
        String email,
        PerfilUsuario perfil
) {
}
