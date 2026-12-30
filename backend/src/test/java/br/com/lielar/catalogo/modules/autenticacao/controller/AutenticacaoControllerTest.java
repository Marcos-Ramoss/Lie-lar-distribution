package br.com.lielar.catalogo.modules.autenticacao.controller;

import br.com.lielar.catalogo.modules.auditoria.repository.RegistroAuditoriaRepository;
import br.com.lielar.catalogo.modules.usuario.entity.PerfilUsuario;
import br.com.lielar.catalogo.modules.usuario.entity.Usuario;
import br.com.lielar.catalogo.modules.usuario.repository.UsuarioRepository;
import br.com.lielar.catalogo.security.JwtService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import org.springframework.web.context.WebApplicationContext;

import static org.assertj.core.api.Assertions.assertThat;
import static org.springframework.security.test.web.servlet.setup.SecurityMockMvcConfigurers.springSecurity;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@ActiveProfiles("test")
class AutenticacaoControllerTest {

    @Autowired
    private WebApplicationContext context;

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Autowired
    private RegistroAuditoriaRepository auditoriaRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private JwtService jwtService;

    private MockMvc mockMvc;
    private Usuario admin;
    private Usuario operador;

    @BeforeEach
    void setUp() {
        mockMvc = MockMvcBuilders.webAppContextSetup(context)
                .apply(springSecurity())
                .build();

        auditoriaRepository.deleteAll();
        usuarioRepository.deleteAll();

        admin = new Usuario();
        admin.setNome("Admin Lie Lar");
        admin.setEmail("admin@lielar.com.br");
        admin.setSenhaHash(passwordEncoder.encode("SenhaForte123!"));
        admin.setPerfil(PerfilUsuario.ADMIN);
        admin.setAtivo(true);
        admin = usuarioRepository.save(admin);

        operador = new Usuario();
        operador.setNome("Operador Lie Lar");
        operador.setEmail("operador@lielar.com.br");
        operador.setSenhaHash(passwordEncoder.encode("SenhaForte123!"));
        operador.setPerfil(PerfilUsuario.OPERADOR);
        operador.setAtivo(true);
        operador = usuarioRepository.save(operador);
    }

    @Test
    void deveAutenticarUsuarioERegistrarAuditoria() throws Exception {
        mockMvc.perform(post("/api/v1/auth/login")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {"email":"ADMIN@lielar.com.br","senha":"SenhaForte123!"}
                                """))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.token").isNotEmpty())
                .andExpect(jsonPath("$.tipo").value("Bearer"))
                .andExpect(jsonPath("$.usuario.email").value("admin@lielar.com.br"))
                .andExpect(jsonPath("$.usuario.perfil").value("ADMIN"))
                .andExpect(jsonPath("$.usuario.senhaHash").doesNotExist());

        assertThat(auditoriaRepository.count()).isEqualTo(1);
    }

    @Test
    void deveRetornar401QuandoSenhaForInvalida() throws Exception {
        mockMvc.perform(post("/api/v1/auth/login")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {"email":"admin@lielar.com.br","senha":"errada"}
                                """))
                .andExpect(status().isUnauthorized())
                .andExpect(jsonPath("$.title").value("Nao autenticado"));
    }

    @Test
    void deveRetornar401EmRotaProtegidaSemToken() throws Exception {
        mockMvc.perform(get("/api/v1/auth/me"))
                .andExpect(status().isUnauthorized());
    }

    @Test
    void deveRetornarUsuarioAtualQuandoTokenForValido() throws Exception {
        String token = jwtService.gerarToken(admin).token();

        mockMvc.perform(get("/api/v1/auth/me")
                        .header(HttpHeaders.AUTHORIZATION, "Bearer " + token))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.email").value("admin@lielar.com.br"))
                .andExpect(jsonPath("$.perfil").value("ADMIN"));
    }

    @Test
    void deveRetornar403QuandoOperadorTentarAcessarRotaDeUsuariosAdmin() throws Exception {
        String tokenOperador = jwtService.gerarToken(operador).token();

        mockMvc.perform(get("/api/v1/admin/usuarios")
                        .header(HttpHeaders.AUTHORIZATION, "Bearer " + tokenOperador))
                .andExpect(status().isForbidden())
                .andExpect(jsonPath("$.title").value("Acesso negado"));
    }
}
