package br.com.lielar.catalogo.modules.autenticacao.controller;

import br.com.lielar.catalogo.modules.autenticacao.dto.request.LoginRequest;
import br.com.lielar.catalogo.modules.autenticacao.dto.response.LoginResponse;
import br.com.lielar.catalogo.modules.autenticacao.dto.response.UsuarioAutenticadoResponse;
import br.com.lielar.catalogo.modules.autenticacao.mapper.AutenticacaoMapper;
import br.com.lielar.catalogo.modules.autenticacao.usecase.AutenticarUsuarioUseCase;
import br.com.lielar.catalogo.security.UsuarioAutenticado;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/auth")
public class AutenticacaoController {

    private final AutenticarUsuarioUseCase autenticarUsuarioUseCase;
    private final AutenticacaoMapper autenticacaoMapper;

    public AutenticacaoController(
            AutenticarUsuarioUseCase autenticarUsuarioUseCase,
            AutenticacaoMapper autenticacaoMapper
    ) {
        this.autenticarUsuarioUseCase = autenticarUsuarioUseCase;
        this.autenticacaoMapper = autenticacaoMapper;
    }

    @PostMapping("/login")
    public ResponseEntity<LoginResponse> autenticar(@Valid @RequestBody LoginRequest request) {
        return ResponseEntity.ok(autenticarUsuarioUseCase.executar(request));
    }

    @GetMapping("/me")
    public ResponseEntity<UsuarioAutenticadoResponse> usuarioAtual(
            @AuthenticationPrincipal UsuarioAutenticado usuario
    ) {
        return ResponseEntity.ok(autenticacaoMapper.paraUsuarioAutenticadoResponse(usuario));
    }
}
