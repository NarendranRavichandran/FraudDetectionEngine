package com.example.fraud.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;

@Configuration
public class SwaggerConfig {

    @Bean
    public OpenAPI fraudAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("Fraud Detection Engine API")
                        .version("1.0")
                        .description("Fraud Detection Rule Engine APIs"));
    }
}