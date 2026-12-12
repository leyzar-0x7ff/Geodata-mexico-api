package io.github.geodata_mexico_api.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;

@Configuration
public class WebAndOpenApiConfig implements WebMvcConfigurer {

    @Override
    public void addCorsMappings(CorsRegistry registry) {
        registry.addMapping("/api/**")
                .allowedOrigins("*")
                .allowedMethods("GET", "OPTIONS")
                .maxAge(3600);
    }

    @Bean
    public OpenAPI mexicoGeodataOpenApi() {
        return new OpenAPI()
                .info(new Info()
                        .title("API de Geodatos de México")
                        .description(
                                "API REST ligera y portátil para consultar los estados y municipios de México, basada en los catálogos oficiales del INEGI")
                        .version("1.0.0")
                        .license(new License().name("Licencia MIT").url("https://opensource.org/licenses/MIT")));
    }
}
