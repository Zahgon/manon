package manon.app.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;
import lombok.RequiredArgsConstructor;
import manon.app.Cfg;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
@RequiredArgsConstructor
public class SwaggerConfig {

    private final Cfg cfg;

    @Bean
    public OpenAPI openAPI() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
