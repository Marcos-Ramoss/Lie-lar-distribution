package br.com.lielar.catalogo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.core.env.Environment;

@SpringBootApplication
public class CatalogoApplication {

    public static void main(String[] args) {
        ConfigurableApplicationContext context = SpringApplication.run(CatalogoApplication.class, args);
        Environment env = context.getEnvironment();

        boolean swaggerEnabled = env.getProperty("springdoc.swagger-ui.enabled", Boolean.class, true);
        if (swaggerEnabled) {
            String port = env.getProperty("server.port", "8080");
            String swaggerPath = env.getProperty("springdoc.swagger-ui.path", "/swagger-ui.html");
            String apiDocsPath = env.getProperty("springdoc.api-docs.path", "/v3/api-docs");

            System.out.println("Swagger UI: http://localhost:" + port + swaggerPath);
            System.out.println("OpenAPI JSON: http://localhost:" + port + apiDocsPath);
        }
    }
}
