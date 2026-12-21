package org.assignment_group_1.backend_api.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {
    @Bean
    public OpenAPI applicationOpenAPI() {
        return new OpenAPI().info(new Info().title("User Role API").version("1.0"));
    }
}
