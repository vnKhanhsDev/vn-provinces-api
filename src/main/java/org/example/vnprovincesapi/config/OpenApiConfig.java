package org.example.vnprovincesapi.config;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.enums.SecuritySchemeIn;
import io.swagger.v3.oas.annotations.enums.SecuritySchemeType;
import io.swagger.v3.oas.annotations.info.Info;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.security.SecurityScheme;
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
        },
        security = @SecurityRequirement(name = "API Key")
)
@SecurityScheme(
        name = "API Key",
        type = SecuritySchemeType.APIKEY,
        in = SecuritySchemeIn.HEADER,
        paramName = "X-API-KEY",
        description = "Enter your API key in the X-API-KEY header"
)
public class OpenApiConfig {
}
