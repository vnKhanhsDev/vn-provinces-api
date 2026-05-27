package org.example.vnprovincesapi.config;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Info;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.context.annotation.Configuration;

@Configuration
@OpenAPIDefinition(
        info = @Info(
                title = "VN Provinces API",
                version = "v1",
                description = "API for Vietnam provinces and wards"
        ),
        tags = {
                @Tag(name = "Address", description = "Vietnam provinces and wards lookup")
        }
)
public class OpenApiConfig {
}
