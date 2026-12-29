package io.github.celikgumusdag.phonebook.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
class OpenApiConfig {

    @Bean
    OpenAPI openApi() {
        return new OpenAPI().info(new Info()
                .title("Phone Book API")
                .version("v1")
                .description("Keep contacts with their phone numbers, email addresses and birthdays.")
                .license(new License().name("MIT")));
    }
}
