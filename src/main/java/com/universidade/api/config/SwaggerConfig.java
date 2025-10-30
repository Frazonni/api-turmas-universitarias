package com.universidade.api.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.Contact;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SwaggerConfig {

    @Bean
    public OpenAPI customOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("API de Gerenciamento de Turmas Universitárias")
                        .version("1.0")
                        .description("API RESTful para controle e gerenciamento de turmas, estudantes, professores e cursos em uma universidade.")
                        .contact(new Contact()
                                .name("Equipe de Desenvolvimento")
                                .email("contato@universidade.edu")));
    }
}