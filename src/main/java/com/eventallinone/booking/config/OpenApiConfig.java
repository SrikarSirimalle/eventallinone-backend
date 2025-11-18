package com.eventallinone.booking.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.Contact;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI eventAllInOneOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("EventAllInOne Booking API")
                        .description("API documentation for the EventAllInOne Booking System")
                        .version("1.0.0")
                        .contact(new Contact()
                                .name("Srikar")
                                .email("support@eventallinone.com")
                                .url("https://eventallinone.vercel.app")));
    }
}
