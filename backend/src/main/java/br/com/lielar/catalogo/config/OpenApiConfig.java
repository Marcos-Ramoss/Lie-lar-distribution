package br.com.lielar.catalogo.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI catalogoOpenApi() {
        return new OpenAPI()
                .info(new Info()
                        .title("Lie Lar - API do Catalogo")
                        .version("v1")
                        .description("API REST do catalogo digital Lie Lar (MVP) preparada para evolucao B2B."));
    }
}
