package ru.gumirov.carmodelclassifier.config;

import io.swagger.v3.oas.models.*;
import io.swagger.v3.oas.models.info.*;
import org.springframework.context.annotation.*;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI openAPI() {
        return new OpenAPI()
            .info(new Info()
                .title("Car Model Classifier API")
                .version("1.0.0")
                .description("API для работы с классификатором моделей автомобилей"));
    }

}
