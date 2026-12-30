package br.com.lielar.catalogo.modules.autenticacao.usecase;

import br.com.lielar.catalogo.common.exception.CredenciaisInvalidasException;
import br.com.lielar.catalogo.modules.auditoria.usecase.RegistrarAuditoriaUseCase;
import br.com.lielar.catalogo.modules.autenticacao.dto.request.LoginRequest;
import br.com.lielar.catalogo.modules.autenticacao.dto.response.LoginResponse;
import br.com.lielar.catalogo.modules.autenticacao.dto.response.UsuarioAutenticadoResponse;
import br.com.lielar.catalogo.modules.autenticacao.mapper.AutenticacaoMapper;
import br.com.lielar.catalogo.modules.usuario.entity.Usuario;
import br.com.lielar.catalogo.modules.usuario.repository.UsuarioRepository;
import br.com.lielar.catalogo.security.JwtService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Locale;

@Service
public class AutenticarUsuarioUseCase {

    private static final String MENSAGEM_CREDENCIAIS_INVALIDAS = "E-mail ou senha invalidos.";
    private static final String TIPO_TOKEN = "Bearer";

    private final UsuarioRepository usuarioRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;
    private final AutenticacaoMapper autenticacaoMapper;
    private final RegistrarAuditoriaUseCase registrarAuditoriaUseCase;

    public AutenticarUsuarioUseCase(
            UsuarioRepository usuarioRepository,
            PasswordEncoder passwordEncoder,
            JwtService jwtService,
            AutenticacaoMapper autenticacaoMapper,
            RegistrarAuditoriaUseCase registrarAuditoriaUseCase
    ) {
        this.usuarioRepository = usuarioRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtService = jwtService;
        this.autenticacaoMapper = autenticacaoMapper;
        this.registrarAuditoriaUseCase = registrarAuditoriaUseCase;
    }

    @Transactional
    public LoginResponse executar(LoginRequest request) {
        String emailNormalizado = request.getEmail().trim().toLowerCase(Locale.ROOT);
        Usuario usuario = usuarioRepository.findByEmailIgnoreCase(emailNormalizado)
                .filter(Usuario::isAtivo)
                .orElseThrow(() -> new CredenciaisInvalidasException(MENSAGEM_CREDENCIAIS_INVALIDAS));

        if (!passwordEncoder.matches(request.getSenha(), usuario.getSenhaHash())) {
            throw new CredenciaisInvalidasException(MENSAGEM_CREDENCIAIS_INVALIDAS);
        }

        JwtService.TokenGerado tokenGerado = jwtService.gerarToken(usuario);
        registrarAuditoriaUseCase.executar(
                usuario.getId(),
                "LOGIN",
                "USUARIO",
                usuario.getId(),
                "Autenticacao administrativa realizada."
        );

        UsuarioAutenticadoResponse usuarioResponse = autenticacaoMapper.paraUsuarioAutenticadoResponse(usuario);

        return new LoginResponse(
                tokenGerado.token(),
                TIPO_TOKEN,
                tokenGerado.expiraEm(),
                usuarioResponse
        );
    }
}
