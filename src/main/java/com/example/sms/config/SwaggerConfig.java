package com.example.sms.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.security.SecurityRequirement;
import io.swagger.v3.oas.models.security.SecurityScheme;

@Configuration
public class SwaggerConfig {

	
	@Bean
	OpenAPI customOpenAPI() {
		
		final String securitySchemeName = "bearerAuth";
		
		return new OpenAPI()
				.info(new Info()
						.title("Student Management System API")
						.version("1.0")
						.description("Spring Boot JWT API"))
					.addSecurityItem(new SecurityRequirement()
							.addList(securitySchemeName))
					.schemaRequirement(
							securitySchemeName,
							new SecurityScheme()
							    .name(securitySchemeName)
							    .type(SecurityScheme.Type.HTTP)
							    .scheme("bearer")
							    .bearerFormat("JWT"));
	}
}
