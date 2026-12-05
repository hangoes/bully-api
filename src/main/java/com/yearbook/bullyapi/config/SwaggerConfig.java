package com.yearbook.bullyapi.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SwaggerConfig {
    @Bean
    public OpenAPI customOpenApi(){
        return new OpenAPI()
                .info(new Info()
                        .title("Bully API")
                        .version("1.0.0")
                        .description("""
                            An unofficial REST API inspired by the iconic game Bully: Scholarship Edition by Rockstar Games. 

                           Explore characters, cliques, and dialogues through an advanced search system featuring up to 21 filter combinations.

                            Made with love for the Bully community.
                            """));
    }
}
